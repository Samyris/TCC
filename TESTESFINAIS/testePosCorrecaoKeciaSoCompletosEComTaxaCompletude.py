# -*- coding: utf-8 -*-
"""
=============================================================================
 Analise Temporal Quantitativa das Metricas CK por IAG
 TCC - Samyris
=============================================================================

Le os arquivos de metricas CK gerados em:
    <base_execucao>/<sistema>/ResultadosCK/<IAG>/resultados_formatados.txt

Para cada uma das 3 execucoes, 8 sistemas e 7 IAGs = 168 arquivos no total.

Combinacoes (IAG, Sistema) marcadas como NAO_FUNCIONOU (codigo nao compilou)
ou como PARCIAL (codigo incompleto / requisitos parcialmente atendidos) sao
EXCLUIDAS de toda a analise. Apenas codigos COMPLETOS (Status = "Sim")
participam dos graficos e estatisticas. As exclusoes ficam registradas em
df_excl e sao reportadas no console.

Produz graficos (PNG).
=============================================================================
"""

import os
import re
import pandas as pd
import numpy as np
import matplotlib.pyplot as plt
import seaborn as sns
from scipy import stats

# -----------------------------------------------------------------------------
# CONFIGURACAO
# -----------------------------------------------------------------------------

EXECUCOES = {
    1: r"C:\Users\Samyris\Documents\CEFET\TCCII\EstudoPiloto",
    2: r"C:\Users\Samyris\Documents\CEFET\TCCII\TCC",
    3: r"C:\Users\Samyris\Documents\CEFET\TCCII\TCC_3VERSION",
}

PASTAS = [
    "ESTOQUE", "GERENCIADORPROJETOS", "RESTAURANTE", "RPG",
    "BANCO", "BIBLIOTECA", "ESTACIONAMENTO", "FINANCAS",
]

IAGS = [
    "AWSCodeWhisperer", "ChatGpt", "ClaudeSonnet", "DeepSeek",
    "Gemini", "GeminiAdvanced", "GitHubCopilot",
]

CATEGORIAS = {
    "coesao":      "Coesão",
    "acoplamento": "Acoplamento",
    "tamanho1":    "Tamanho 1",
    "tamanho2":    "Tamanho 2",
    "tamanho3":    "Tamanho 3",
    "tamanho4":    "Tamanho 4",
    "ocultacao":   "Ocultação",
    "heranca":     "Herança",
}

PASTA_SAIDA = "saidas"

# Marcadores no arquivo resultados_formatados.txt:
#   NAO_FUNCIONOU -> exclui o arquivo da analise (codigo nao compilou)
#   PARCIAL       -> mantem o arquivo (codigo compilou e tem CK validas)
#                    mas marca o caso como 'funcionalidade parcial'
#                    (dados mocados, requisitos parcialmente atendidos, etc.)
MARCADOR_NAO_FUNCIONOU = "NAO_FUNCIONOU"
MARCADOR_PARCIAL       = "PARCIAL"


# -----------------------------------------------------------------------------
# PARSE DOS ARQUIVOS .TXT
# -----------------------------------------------------------------------------

# Sentinel retornado quando o arquivo contem o marcador NAO_FUNCIONOU.
# Diferente de DataFrame vazio (que indica erro de parse) e de None
# (que indica arquivo ausente).
class _NaoFuncionou:
    pass
NAO_FUNCIONOU_SENTINEL = _NaoFuncionou()


def parse_arquivo_metricas(filepath: str):
    """Le um arquivo resultados_formatados.txt.

    Retorna:
      - NAO_FUNCIONOU_SENTINEL  se o arquivo contiver 'NAO_FUNCIONOU' (codigo nao compilou)
      - DataFrame com coluna 'Status' = "Sim" ou "Parcial" caso contrario
      - DataFrame vazio se ocorrer falha de parse
    """
    with open(filepath, "r", encoding="utf-8", errors="replace") as f:
        conteudo = f.read()

    conteudo_upper = conteudo.upper()

    # Marcador NAO_FUNCIONOU -> exclui o arquivo
    if MARCADOR_NAO_FUNCIONOU in conteudo_upper:
        return NAO_FUNCIONOU_SENTINEL

    # Marcador PARCIAL -> arquivo eh lido normalmente, mas Status = 'Parcial'
    status = "Parcial" if MARCADOR_PARCIAL in conteudo_upper else "Sim"

    registros = []
    for chave_cat, rotulo_cat in CATEGORIAS.items():
        m_nomes = re.search(
            rf"metricas_{chave_cat}\s*=\s*\[(.*?)\]",
            conteudo, flags=re.DOTALL,
        )
        m_dados = re.search(
            rf"dados_{chave_cat}\s*=\s*\[(.*?)\](?=\s*(?:metricas_|$))",
            conteudo, flags=re.DOTALL,
        )
        if not m_nomes or not m_dados:
            continue

        nomes = re.findall(r'"([^"]+)"', m_nomes.group(1))
        triplas = re.findall(
            r"\[\s*(-?\d+(?:\.\d+)?)\s*,\s*(-?\d+(?:\.\d+)?)\s*,\s*(-?\d+(?:\.\d+)?)\s*\]",
            m_dados.group(1),
        )
        for nome, (bom, reg, ruim) in zip(nomes, triplas):
            registros.append({
                "Categoria": rotulo_cat,
                "Metrica":   nome,
                "Bom_%":     float(bom),
                "Regular_%": float(reg),
                "Ruim_%":    float(ruim),
                "Status":    status,
            })

    return pd.DataFrame(registros)


def carregar_todos_dados(execucoes: dict, pastas: list, iags: list):
    """Le todos os arquivos. Retorna (df_long, df_exclusoes).

    SOMENTE codigos COMPLETOS (Status = "Sim") entram em df_long.
    Sao EXCLUIDOS da analise:
      - NAO_FUNCIONOU : codigo nao compilou ou nao foi gerado
      - PARCIAL       : codigo compilou mas cumpriu apenas parcialmente os
                        requisitos (dados mocados, requisitos parciais, etc.)

    Ambos os tipos de exclusao sao registrados em df_excl (com a coluna 'Tipo'),
    apenas para conhecimento e relato. Eles NAO participam de nenhuma analise
    (qualidade estrutural ou confiabilidade).
    """
    todos = []
    ausentes = []
    excluidos = []          # NAO_FUNCIONOU + PARCIAL
    total_esperado = len(execucoes) * len(pastas) * len(iags)
    print(f"  Esperado: {total_esperado} arquivos "
          f"({len(execucoes)} exec x {len(pastas)} sistemas x {len(iags)} IAGs)")

    for exec_num, base in execucoes.items():
        n_lidos = 0
        n_nf = 0
        n_parcial = 0
        for sistema in pastas:
            for iag in iags:
                caminho = os.path.join(
                    base, sistema, "ResultadosCK", iag, "resultados_formatados.txt"
                )
                if not os.path.exists(caminho):
                    ausentes.append(caminho)
                    continue

                resultado = parse_arquivo_metricas(caminho)

                # Marcado como NAO_FUNCIONOU -> exclui da analise
                if resultado is NAO_FUNCIONOU_SENTINEL:
                    excluidos.append({
                        "Execucao": exec_num,
                        "Sistema":  sistema,
                        "IAG":      iag,
                        "Tipo":     "NAO_FUNCIONOU",
                        "Motivo":   "Codigo nao compilou ou nao foi gerado",
                        "Caminho":  caminho,
                    })
                    n_nf += 1
                    continue

                if resultado.empty:
                    print(f"  [aviso] arquivo vazio/sem parse: {caminho}")
                    continue

                # Marcado como PARCIAL -> exclui da analise tambem
                # (codigo incompleto nao deve ser avaliado pelas metricas CK)
                if (resultado["Status"] == "Parcial").any():
                    excluidos.append({
                        "Execucao": exec_num,
                        "Sistema":  sistema,
                        "IAG":      iag,
                        "Tipo":     "PARCIAL",
                        "Motivo":   "Codigo incompleto (requisitos parcialmente atendidos)",
                        "Caminho":  caminho,
                    })
                    n_parcial += 1
                    continue

                resultado["Execucao"] = exec_num
                resultado["Sistema"]  = sistema
                resultado["IAG"]      = iag
                todos.append(resultado)
                n_lidos += 1

        sufixos = []
        if n_nf:
            sufixos.append(f"{n_nf} NAO_FUNCIONOU")
        if n_parcial:
            sufixos.append(f"{n_parcial} PARCIAL")
        sufixo = f"  ({', '.join(sufixos)} excluidos)" if sufixos else ""
        print(f"  Execucao {exec_num}: {n_lidos}/{len(pastas)*len(iags)} "
              f"arquivos completos lidos{sufixo}")

    if excluidos:
        n_nf_tot = sum(1 for e in excluidos if e["Tipo"] == "NAO_FUNCIONOU")
        n_pa_tot = sum(1 for e in excluidos if e["Tipo"] == "PARCIAL")
        print(f"\n  [INFO] {len(excluidos)} combinacao(oes) excluida(s) da analise "
              f"({n_nf_tot} NAO_FUNCIONOU + {n_pa_tot} PARCIAL):")
        for e in excluidos:
            print(f"    - E{e['Execucao']}  {e['IAG']:20s} / {e['Sistema']:20s} [{e['Tipo']}]")

    if ausentes:
        print(f"\n  [INFO] {len(ausentes)} arquivo(s) ausente(s).")
        for a in ausentes[:10]:
            print(f"    - {a}")
        if len(ausentes) > 10:
            print(f"    ... e mais {len(ausentes) - 10}")

    if not todos:
        raise FileNotFoundError(
            "Nenhum arquivo completo lido com sucesso. Verifique os caminhos em EXECUCOES."
        )

    df_long = pd.concat(todos, ignore_index=True)
    df_excl = pd.DataFrame(excluidos)
    return df_long, df_excl


# -----------------------------------------------------------------------------
# ANALISES QUANTITATIVAS
# -----------------------------------------------------------------------------

def calcular_taxas_completude(df_long, df_excl, execucoes, pastas, iags):
    """Calcula taxas de completude por IAG (agregada e por execucao).

    Retorna dois dicionarios:
      - taxa_agregada[iag] = N_Sim_total / N_total           (uma taxa por IAG)
      - taxa_por_exec[(iag, execucao)] = N_Sim_naquela_exec / N_sistemas

    Usados para multiplicar Bom% nos graficos de qualidade efetiva.
    """
    n_total_iag = len(execucoes) * len(pastas)
    n_total_por_exec = len(pastas)

    taxa_agregada = {}
    taxa_por_exec = {}

    for iag in iags:
        sub = df_long[df_long["IAG"] == iag]
        n_sim_total = sub.groupby(["Execucao", "Sistema"]).ngroups
        taxa_agregada[iag] = n_sim_total / n_total_iag if n_total_iag else 0.0

        for exec_num in execucoes:
            sub_exec = sub[sub["Execucao"] == exec_num]
            n_sim_exec = sub_exec.groupby("Sistema").ngroups
            taxa_por_exec[(iag, exec_num)] = (
                n_sim_exec / n_total_por_exec if n_total_por_exec else 0.0
            )

    return taxa_agregada, taxa_por_exec


def resumo_por_iag_execucao(df):
    return (df.groupby(["IAG", "Execucao"])[["Bom_%", "Regular_%", "Ruim_%"]]
            .mean().round(2).reset_index().sort_values(["IAG", "Execucao"]))


def resumo_por_iag_categoria(df):
    return (df.groupby(["IAG", "Execucao", "Categoria"])[["Bom_%", "Regular_%", "Ruim_%"]]
            .mean().round(2).reset_index())


def media_geral_por_iag(df):
    return (df.groupby("IAG")[["Bom_%", "Regular_%", "Ruim_%"]]
            .mean().round(2).reset_index().sort_values("Bom_%", ascending=False))


def deltas_entre_execucoes(df):
    pivot = df.pivot_table(index=["IAG", "Categoria", "Metrica"],
                           columns="Execucao", values="Bom_%",
                           aggfunc="mean").reset_index()
    for col in [1, 2, 3]:
        if col not in pivot.columns:
            pivot[col] = np.nan
    pivot["Delta_E2_E1"] = (pivot[2] - pivot[1]).round(2)
    pivot["Delta_E3_E2"] = (pivot[3] - pivot[2]).round(2)
    pivot["Delta_E3_E1"] = (pivot[3] - pivot[1]).round(2)
    pivot = pivot.rename(columns={1: "E1_Bom_%", 2: "E2_Bom_%", 3: "E3_Bom_%"})
    return pivot


def estabilidade_por_iag(df):
    """Estabilidade temporal por IAG, com criterio rigoroso de inclusao.

    Calcula a variacao SEMPRE PAREADA POR SISTEMA: para cada sistema, so se
    computa desvio-padrao entre as execucoes se aquele sistema foi completo
    em PELO MENOS 2 execucoes. Casos como Claude/Financas com F-F-C (apenas
    1 execucao completa) sao descartados desse sistema, evitando misturar
    variacao entre execucoes com variacao entre sistemas distintos.

    Para cada IAG, o desvio-padrao final eh a MEDIA dos desvios-padrao dos
    sistemas elegiveis (com >=2 execucoes completas). O CV (%) eh calculado
    sobre a media dos sistemas elegiveis. Se a IAG tem menos de 2 sistemas
    elegiveis, todos os indicadores ficam NaN.

    Colunas:
      - E1_Bom_%, E2_Bom_%, E3_Bom_% : media de Bom% por execucao (sobre os
                                       sistemas elegiveis daquela execucao)
      - Media_sistemas_elegiveis     : media de Bom% sobre os sistemas elegiveis
      - DesvioPadrao                 : media dos sigmas-por-sistema elegiveis
      - CV_%                         : DesvioPadrao / Media * 100
      - N_sistemas_elegiveis         : qtos sistemas tinham >=2 execucoes completas
      - Tendencia_E3_E1              : diferenca media (E3 - E1), so sobre
                                       sistemas com ambas E1 e E3 completas
    """
    # Media de Bom_% por (IAG, Sistema, Execucao)
    base = df.groupby(["IAG", "Sistema", "Execucao"])["Bom_%"].mean().reset_index()

    resultados = []
    for iag in base["IAG"].unique():
        sub = base[base["IAG"] == iag]
        # Pivot: sistemas nas linhas, execucoes nas colunas
        pivot = sub.pivot_table(index="Sistema", columns="Execucao", values="Bom_%")

        # Sistemas elegiveis: aqueles com >=2 execucoes completas
        elegiveis = pivot[pivot.notna().sum(axis=1) >= 2]
        n_elegiveis = len(elegiveis)

        if n_elegiveis < 2:
            # IAG com menos de 2 sistemas elegiveis -> dados insuficientes
            resultados.append({
                "IAG": iag,
                "E1_Bom_%": np.nan, "E2_Bom_%": np.nan, "E3_Bom_%": np.nan,
                "Media_sistemas_elegiveis": np.nan,
                "DesvioPadrao": np.nan,
                "CV_%": np.nan,
                "N_sistemas_elegiveis": n_elegiveis,
                "Tendencia_E3_E1": np.nan,
            })
            continue

        # Desvio-padrao POR SISTEMA (entre as execucoes que ele tem)
        sigmas_por_sistema = elegiveis.std(axis=1, skipna=True)
        sigma_iag = sigmas_por_sistema.mean()

        # Media de Bom% por execucao sobre os sistemas elegiveis
        media_por_exec = elegiveis.mean(axis=0, skipna=True)
        media_global   = elegiveis.stack().mean()
        cv = (sigma_iag / media_global * 100) if media_global else np.nan

        # Tendencia E3 - E1: media da diferenca, so sobre sistemas com ambas
        if 1 in elegiveis.columns and 3 in elegiveis.columns:
            par_e1_e3 = elegiveis[[1, 3]].dropna()
            tendencia = (par_e1_e3[3] - par_e1_e3[1]).mean() if not par_e1_e3.empty else np.nan
        else:
            tendencia = np.nan

        resultados.append({
            "IAG": iag,
            "E1_Bom_%": round(media_por_exec.get(1, np.nan), 2) if 1 in media_por_exec else np.nan,
            "E2_Bom_%": round(media_por_exec.get(2, np.nan), 2) if 2 in media_por_exec else np.nan,
            "E3_Bom_%": round(media_por_exec.get(3, np.nan), 2) if 3 in media_por_exec else np.nan,
            "Media_sistemas_elegiveis": round(media_global, 2),
            "DesvioPadrao":             round(sigma_iag, 2),
            "CV_%":                     round(cv, 2) if not np.isnan(cv) else np.nan,
            "N_sistemas_elegiveis":     n_elegiveis,
            "Tendencia_E3_E1":          round(tendencia, 2) if not np.isnan(tendencia) else np.nan,
        })

    return pd.DataFrame(resultados).sort_values("DesvioPadrao", na_position="last")


def teste_friedman_por_iag(df):
    """Teste de Friedman comparando E1 vs E2 vs E3.
    Cada par (Sistema, Metrica) e uma observacao pareada."""
    resultados = []
    for iag, sub in df.groupby("IAG"):
        pivot = sub.pivot_table(
            index=["Sistema", "Metrica"], columns="Execucao", values="Bom_%"
        ).dropna()
        if pivot.shape[1] < 3 or pivot.shape[0] < 3:
            resultados.append({"IAG": iag, "Estatistica": np.nan, "p_valor": np.nan,
                               "Significativo_5%": "dados insuficientes",
                               "N_observacoes": pivot.shape[0]})
            continue
        try:
            stat, p = stats.friedmanchisquare(pivot[1], pivot[2], pivot[3])
        except Exception:
            stat, p = np.nan, np.nan
        resultados.append({
            "IAG": iag,
            "Estatistica": round(stat, 3) if not np.isnan(stat) else np.nan,
            "p_valor":     round(p, 4)    if not np.isnan(p)    else np.nan,
            "Significativo_5%": "Sim" if (p is not None and not np.isnan(p) and p < 0.05) else "Nao",
            "N_observacoes":  pivot.shape[0],
        })
    return pd.DataFrame(resultados).sort_values("p_valor")


def metricas_que_mais_pioraram_e_melhoraram(df_deltas, top_n=15):
    base = df_deltas.dropna(subset=["Delta_E3_E1"]).copy()
    melhorou = base.sort_values("Delta_E3_E1", ascending=False).head(top_n)
    piorou   = base.sort_values("Delta_E3_E1", ascending=True).head(top_n)
    cols = ["IAG", "Categoria", "Metrica", "E1_Bom_%", "E3_Bom_%", "Delta_E3_E1"]
    return melhorou[cols].reset_index(drop=True), piorou[cols].reset_index(drop=True)


# -----------------------------------------------------------------------------
# CONFIABILIDADE (GERACAO DE CODIGO COMPLETO) + QUALIDADE ESTRUTURAL
#
# Os casos NAO_FUNCIONOU (codigo nao compilou) e PARCIAL (codigo incompleto)
# sao excluidos de df_long. Todas as analises operam SOMENTE sobre codigo
# completo (Status == "Sim").
#
# Aqui reportamos, por IAG:
#   - quantos casos foram completos vs parciais vs nao funcionaram;
#   - a taxa de codigo completo (N_Sim / N_total);
#   - a qualidade estrutural media (Bom%) sobre os casos completos.
# -----------------------------------------------------------------------------

def reliability_por_iag(df_long, df_excl, execucoes, pastas, iags):
    """Confiabilidade (codigo completo) e qualidade estrutural por IAG.

    Para cada IAG, sobre o total de tentativas (execucoes x sistemas):
      - N_Sim                   : tentativas com codigo completo (na analise)
      - N_PARCIAL               : tentativas com codigo incompleto (excluidas)
      - N_NAO_FUNCIONOU         : tentativas sem codigo compilavel (excluidas)
      - N_ausente               : arquivos nao encontrados
      - Taxa_codigo_completo_%  : N_Sim / N_total
      - Bom_%                   : media de "Bom" sobre os casos completos
    """
    n_total = len(execucoes) * len(pastas)

    resultados = []
    for iag in iags:
        sub = df_long[df_long["IAG"] == iag]
        n_sim = sub.groupby(["Execucao", "Sistema"]).ngroups

        n_nf = n_pa = 0
        if df_excl is not None and not df_excl.empty:
            mask_iag = df_excl["IAG"] == iag
            n_nf = int((mask_iag & (df_excl["Tipo"] == "NAO_FUNCIONOU")).sum())
            n_pa = int((mask_iag & (df_excl["Tipo"] == "PARCIAL")).sum())

        n_aus = max(0, n_total - n_sim - n_nf - n_pa)

        taxa_completo = (n_sim / n_total * 100) if n_total else 0.0
        # Bom% calculado como MEDIA DE MEDIAS por categoria:
        # 1) media de Bom_% dentro de cada categoria CK
        # 2) media dessas medias entre as 8 categorias (cada categoria pesa igual)
        if sub.empty:
            bom = np.nan
        else:
            medias_categoria = sub.groupby("Categoria")["Bom_%"].mean()
            bom = medias_categoria.mean()

        # Qualidade Efetiva = (Taxa de Completude) x (% de Metricas Boas)
        # Combina em um unico indice a capacidade de entregar codigo completo
        # com a qualidade estrutural desse codigo. Penaliza IAGs com Bom% alto
        # mas baixa cobertura, e vice-versa.
        if np.isnan(bom):
            qualidade_efetiva = np.nan
        else:
            qualidade_efetiva = (taxa_completo / 100) * bom

        resultados.append({
            "IAG":                       iag,
            "N_total":                   n_total,
            "N_Sim":                     n_sim,
            "N_PARCIAL":                 n_pa,
            "N_NAO_FUNCIONOU":           n_nf,
            "N_ausente":                 n_aus,
            "Taxa_codigo_completo_%":    round(taxa_completo, 1),
            "Bom_%":                     round(bom, 1) if not np.isnan(bom) else np.nan,
            "Qualidade_Efetiva_%":       round(qualidade_efetiva, 1) if not np.isnan(qualidade_efetiva) else np.nan,
        })

    return (pd.DataFrame(resultados)
            .sort_values(["Qualidade_Efetiva_%", "Bom_%"], ascending=[False, False])
            .reset_index(drop=True))


def reliability_por_iag_execucao(df_long, df_excl, execucoes, pastas, iags):
    """Versao da confiabilidade/qualidade desagregada por execucao."""
    n_total_por_exec = len(pastas)

    resultados = []
    for exec_num in execucoes:
        for iag in iags:
            sub = df_long[(df_long["IAG"] == iag) & (df_long["Execucao"] == exec_num)]
            n_sim = sub.groupby("Sistema").ngroups

            n_nf = n_pa = 0
            if df_excl is not None and not df_excl.empty:
                mask = (df_excl["IAG"] == iag) & (df_excl["Execucao"] == exec_num)
                n_nf = int((mask & (df_excl["Tipo"] == "NAO_FUNCIONOU")).sum())
                n_pa = int((mask & (df_excl["Tipo"] == "PARCIAL")).sum())

            n_aus = max(0, n_total_por_exec - n_sim - n_nf - n_pa)

            taxa_completo = (n_sim / n_total_por_exec * 100) if n_total_por_exec else 0.0
            # Bom% calculado como MEDIA DE MEDIAS por categoria (cada categoria pesa igual)
            if sub.empty:
                bom = np.nan
            else:
                medias_categoria = sub.groupby("Categoria")["Bom_%"].mean()
                bom = medias_categoria.mean()

            resultados.append({
                "IAG":                       iag,
                "Execucao":                  exec_num,
                "N_Sim":                     n_sim,
                "N_PARCIAL":                 n_pa,
                "N_NAO_FUNCIONOU":           n_nf,
                "N_ausente":                 n_aus,
                "Taxa_codigo_completo_%":    round(taxa_completo, 1),
                "Bom_%":                     round(bom, 1) if not np.isnan(bom) else np.nan,
            })

    return (pd.DataFrame(resultados)
            .sort_values(["Execucao", "Bom_%", "Taxa_codigo_completo_%"],
                         ascending=[True, False, False])
            .reset_index(drop=True))


def grafico_reliability(df_rel, caminho):
    """Dois paineis lado a lado por IAG:
       Esquerda -> Taxa de codigo completo (%) - confiabilidade
       Direita  -> Qualidade estrutural media (Bom%) - somente codigos completos
    """
    base = df_rel.sort_values("Taxa_codigo_completo_%", ascending=True)
    iags = base["IAG"].tolist()
    y = np.arange(len(iags))

    fig, (ax1, ax2) = plt.subplots(
        1, 2, figsize=(14, max(4.5, len(iags) * 0.75)), sharey=True
    )

    # Painel 1: taxa de codigo completo
    cores_taxa = ["#27ae60" if v >= 75 else "#f39c12" if v >= 50 else "#c0392b"
                  for v in base["Taxa_codigo_completo_%"]]
    ax1.barh(y, base["Taxa_codigo_completo_%"], color=cores_taxa)
    for i, (v, n_s, n_t) in enumerate(zip(
        base["Taxa_codigo_completo_%"], base["N_Sim"], base["N_total"]
    )):
        ax1.text(v + 1, i, f"{v:.0f}%  ({n_s}/{n_t})", va="center", fontsize=8)
    ax1.set_yticks(y)
    ax1.set_yticklabels(iags)
    ax1.set_xlim(0, 110)
    ax1.set_xlabel("% de tentativas com código completo")
    ax1.set_title("Confiabilidade: geração de código completo")

    # Painel 2: qualidade estrutural media (somente completos)
    ax2.barh(y, base["Bom_%"].fillna(0), color="#2c7fb8")
    for i, v in enumerate(base["Bom_%"]):
        if pd.notna(v):
            ax2.text(v + 1, i, f"{v:.1f}%", va="center", fontsize=8)
        else:
            ax2.text(2, i, "sem dados", va="center", fontsize=8, color="#888")
    ax2.set_xlim(0, 110)
    ax2.set_xlabel('% de métricas "Bom" (somente códigos completos)')
    ax2.set_title("Qualidade estrutural dos códigos completos")

    fig.suptitle("Confiabilidade vs Qualidade Estrutural por IAG", y=1.02, fontsize=13)
    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


def grafico_qualidade_efetiva(df_rel, caminho):
    """Indice de Qualidade Efetiva por IAG.

    Qualidade Efetiva = Taxa de Completude  x  % de Metricas "Bom"

    O grafico mostra, para cada IAG, tres barras:
      1. Taxa de codigo completo (%)
      2. % Bom condicional (qualidade quando o codigo foi gerado)
      3. Qualidade Efetiva (combina os dois)

    Permite ver de forma direta quais IAGs combinam alta confiabilidade com
    alta qualidade estrutural — versus quais possuem qualidade estrutural alta
    apenas porque entregam pouco.
    """
    # Remove IAGs sem dados (Bom_% NaN)
    base = (df_rel.dropna(subset=["Qualidade_Efetiva_%"])
                  .sort_values("Qualidade_Efetiva_%", ascending=True))
    if base.empty:
        print("[aviso] qualidade_efetiva: nenhuma IAG com dados; grafico nao gerado.")
        return

    iags = base["IAG"].tolist()
    y = np.arange(len(iags))
    altura = 0.26

    fig, ax = plt.subplots(figsize=(13, max(5.5, len(iags) * 0.95)))

    ax.barh(y - altura, base["Taxa_codigo_completo_%"], altura,
            color="#a9dfbf", label="Taxa de código completo (%)")
    ax.barh(y,          base["Bom_%"], altura,
            color="#52be80", label='% Bom condicional (sobre códigos completos)')
    ax.barh(y + altura, base["Qualidade_Efetiva_%"], altura,
            color="#196f3d",
            label="Qualidade Efetiva (= Taxa de Completude × % Bom)")

    for i, (taxa, bom, ef, n_sim, n_tot) in enumerate(zip(
        base["Taxa_codigo_completo_%"], base["Bom_%"], base["Qualidade_Efetiva_%"],
        base["N_Sim"], base["N_total"]
    )):
        ax.text(taxa + 0.8, i - altura, f"{taxa:.1f}%  ({n_sim}/{n_tot})",
                va="center", fontsize=8)
        ax.text(bom  + 0.8, i,           f"{bom:.1f}%",  va="center", fontsize=8)
        ax.text(ef   + 0.8, i + altura,  f"{ef:.1f}%",   va="center", fontsize=8, fontweight="bold")

    ax.set_yticks(y)
    ax.set_yticklabels(iags)
    ax.set_xlim(0, 110)
    ax.set_xlabel("Percentual (%)")
    ax.set_title("Qualidade Efetiva por IAG\n"
                 "(combina completude de entrega e qualidade estrutural)")
    ax.legend(loc="upper center", bbox_to_anchor=(0.5, -0.12),
              ncol=3, fontsize=9, frameon=True)

    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


def grafico_qualidade_efetiva_solo(df_rel, caminho):
    """Grafico solo de Qualidade Efetiva por IAG.

    Mostra somente o indice Qualidade Efetiva (= Taxa Completude x % Bom),
    em barras horizontais ordenadas do maior para o menor. Visualizacao mais
    limpa e direta, ideal para destacar o ranking final entre as ferramentas.
    """
    base = (df_rel.dropna(subset=["Qualidade_Efetiva_%"])
                  .sort_values("Qualidade_Efetiva_%", ascending=True))
    if base.empty:
        print("[aviso] qualidade_efetiva_solo: nenhuma IAG com dados; grafico nao gerado.")
        return

    iags = base["IAG"].tolist()
    valores = base["Qualidade_Efetiva_%"].tolist()
    y = np.arange(len(iags))

    # Cores graduadas conforme o valor: verde quanto maior, vermelho quanto menor
    cores = ["#27ae60" if v >= 60 else
             "#f39c12" if v >= 40 else
             "#c0392b" for v in valores]

    fig, ax = plt.subplots(figsize=(11, max(4.5, len(iags) * 0.7)))
    ax.barh(y, valores, color=cores, edgecolor="white", linewidth=0.8)

    # Anotacao com o valor e os dois componentes (para o leitor entender de onde veio)
    for i, (v, taxa, bom, n_sim, n_tot) in enumerate(zip(
        valores, base["Taxa_codigo_completo_%"], base["Bom_%"],
        base["N_Sim"], base["N_total"]
    )):
        ax.text(v + 1, i,
                f"{v:.1f}%   (= {taxa:.0f}% [{n_sim}/{n_tot}] completude × {bom:.1f}% Bom)",
                va="center", fontsize=9)

    ax.set_yticks(y)
    ax.set_yticklabels(iags, fontsize=10)
    ax.set_xlim(0, 110)
    ax.set_xlabel("Qualidade Efetiva (%)", fontsize=11)
    ax.set_title("Qualidade Efetiva por IAG\n"
                 "Taxa de Completude × Percentual de Métricas \"Bom\"",
                 fontsize=12)
    ax.axvline(x=50, color="#888", linestyle="--", linewidth=0.8, alpha=0.6)

    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()

def configurar_plot():
    sns.set_theme(style="whitegrid", context="notebook")
    plt.rcParams["axes.titlesize"] = 13
    plt.rcParams["axes.labelsize"] = 11
    plt.rcParams["figure.dpi"] = 110


def grafico_barras_empilhadas(df, caminho, taxa_por_exec=None):
    """Barras empilhadas Bom/Regular/Ruim por IAG e execucao.

    A media eh calculada como MEDIA DE MEDIAS POR CATEGORIA: primeiro
    calcula-se a media de Bom/Regular/Ruim DENTRO de cada uma das 8
    categorias CK; depois tira-se a media ENTRE as 8 categorias. Assim,
    cada categoria pesa igual no resultado, independentemente de quantas
    metricas ela contem (Coesao com 2 metricas pesa o mesmo que Tamanho
    com 30 metricas).

    Quando taxa_por_exec eh fornecido (dict {(iag, exec) -> taxa 0..1}),
    cada media eh multiplicada pela taxa de completude daquela IAG NAQUELA
    execucao. Isso transforma os valores em "efetivos": uma IAG que so
    completou 50% dos sistemas em E1 tem todas as barras daquela execucao
    reduzidas a metade, refletindo a confiabilidade real.

    Como Bom% + Regular% + Ruim% deixam de somar 100% (somam = taxa * 100),
    o espaco que falta para 100 representa "nao gerado / incompleto" e e
    exibido em cinza claro no topo da barra.
    """
    # Passo 1: media DENTRO de cada categoria (por IAG, Execucao, Categoria)
    # Passo 2: media ENTRE as categorias (por IAG, Execucao)
    medias_por_categoria = (df.groupby(["IAG", "Execucao", "Categoria"])
                             [["Bom_%", "Regular_%", "Ruim_%"]].mean())
    agg = medias_por_categoria.groupby(["IAG", "Execucao"]).mean()

    fig, ax = plt.subplots(figsize=(13, 6.5))
    iags = sorted(df["IAG"].unique())
    execs = [1, 2, 3]
    largura = 0.25
    x_base = np.arange(len(iags))
    cores = {"Bom_%": "#2ecc71", "Regular_%": "#f1c40f",
             "Ruim_%": "#e74c3c", "Nao_gerado": "#dcdcdc"}
    legenda = set()

    for i, e in enumerate(execs):
        x = x_base + (i - 1) * largura
        vb, vr, vu, vn = [], [], [], []
        for iag in iags:
            taxa = taxa_por_exec.get((iag, e), 0.0) if taxa_por_exec else 1.0
            if (iag, e) in agg.index:
                b = agg.loc[(iag, e), "Bom_%"]     * taxa
                r = agg.loc[(iag, e), "Regular_%"] * taxa
                u = agg.loc[(iag, e), "Ruim_%"]    * taxa
            else:
                b = r = u = 0
            # "Nao gerado" preenche o espaco ate 100 quando taxa < 1
            ng = 100 - (b + r + u) if taxa_por_exec else 0
            vb.append(b); vr.append(r); vu.append(u); vn.append(max(0, ng))

        vb_arr = np.array(vb); vr_arr = np.array(vr); vu_arr = np.array(vu)

        ax.bar(x, vb, largura, color=cores["Bom_%"],
               label="Bom" if "Bom" not in legenda else None)
        ax.bar(x, vr, largura, bottom=vb_arr, color=cores["Regular_%"],
               label="Regular" if "Regular" not in legenda else None)
        ax.bar(x, vu, largura, bottom=vb_arr + vr_arr, color=cores["Ruim_%"],
               label="Ruim" if "Ruim" not in legenda else None)
        if taxa_por_exec:
            ax.bar(x, vn, largura, bottom=vb_arr + vr_arr + vu_arr,
                   color=cores["Nao_gerado"], edgecolor="white", linewidth=0.5,
                   label="Não gerado / incompleto" if "Nao_gerado" not in legenda else None)
            legenda.add("Nao_gerado")
        legenda.update(["Bom", "Regular", "Ruim"])

        for xi, iag in zip(x, iags):
            ax.text(xi, 102, f"E{e}", ha="center", va="bottom", fontsize=8, color="#444")
            if taxa_por_exec:
                taxa = taxa_por_exec.get((iag, e), 0.0)
                taxa_pct = taxa * 100
                n_sis = len(PASTAS)
                n_completos = int(round(taxa * n_sis))
                # Cor da etiqueta varia conforme a taxa (vermelho=baixa, verde=alta)
                if taxa >= 0.75:
                    cor = "#1e8449"
                elif taxa >= 0.50:
                    cor = "#b9770e"
                else:
                    cor = "#a93226"
                ax.text(xi, -4,
                        f"{taxa_pct:.0f}%\n({n_completos}/{n_sis})",
                        ha="center", va="top",
                        fontsize=8, color=cor, fontweight="bold")

    ax.set_xticks(x_base)
    ax.set_xticklabels(iags, rotation=20, ha="right")
    ax.set_ylim(-15 if taxa_por_exec else 0, 110)
    if taxa_por_exec:
        ax.set_ylabel("% efetivo (Bom/Regular/Ruim × taxa de completude)")
        ax.set_title("Composição Bom / Regular / Ruim efetiva por IAG e Execução\n"
                     "Números abaixo das barras: taxa de completude por execução (sistemas completos / total)")
    else:
        ax.set_ylabel("% médio das métricas CK")
        ax.set_title("Composição Bom / Regular / Ruim por IAG e Execução")
    # Legenda FORA do grafico (abaixo), em uma linha unica, para nao cobrir as barras
    ax.legend(loc="upper center", bbox_to_anchor=(0.5, -0.18),
              ncol=4, frameon=True)
    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


def heatmap_por_execucao(df, caminho, taxa_por_exec=None):
    """Heatmap IAG x Categoria por execucao.

    Quando taxa_por_exec eh fornecido (dict {(iag, exec) -> taxa 0..1}),
    cada celula eh multiplicada pela taxa de completude daquela IAG na
    respectiva execucao, transformando o valor em Qualidade Efetiva. Alem
    disso, a taxa de completude eh exibida ao lado do nome da IAG (na
    versao efetiva).
    """
    n_sis = len(PASTAS)
    fig, axes = plt.subplots(1, 3, figsize=(19, 5.5))
    for ax, e in zip(axes, [1, 2, 3]):
        sub = df[df["Execucao"] == e]
        if sub.empty:
            ax.set_title(f"Execução {e} - sem dados")
            continue
        pivot = sub.pivot_table(index="IAG", columns="Categoria",
                                values="Bom_%", aggfunc="mean")
        if taxa_por_exec:
            # Multiplica cada linha (IAG) pela respectiva taxa naquela execucao
            for iag in pivot.index:
                taxa = taxa_por_exec.get((iag, e), 0.0)
                pivot.loc[iag] = pivot.loc[iag] * taxa
            # Renomeia o indice incluindo a taxa de completude
            novos_indices = {}
            for iag in pivot.index:
                taxa = taxa_por_exec.get((iag, e), 0.0)
                taxa_pct = taxa * 100
                n_completos = int(round(taxa * n_sis))
                novos_indices[iag] = f"{iag}\n({taxa_pct:.0f}% — {n_completos}/{n_sis})"
            pivot = pivot.rename(index=novos_indices)
        pivot = pivot.round(0)
        cbar_label = "Qualidade Efetiva (%)" if taxa_por_exec else "% Bom"
        sns.heatmap(pivot, annot=True, fmt=".0f", cmap="RdYlGn",
                    vmin=0, vmax=100, ax=ax, cbar_kws={"label": cbar_label})

        # Titulo da execucao: inclui a taxa media de completude (so na versao efetiva)
        if taxa_por_exec:
            iags_da_exec = sub["IAG"].unique()
            taxa_media = np.mean([taxa_por_exec.get((iag, e), 0.0)
                                  for iag in IAGS]) * 100
            ax.set_title(f"Execução {e}")
        else:
            ax.set_title(f"Execução {e}")
        ax.set_xlabel("")
        ax.set_ylabel("")
        ax.tick_params(axis="x", rotation=30)
        ax.tick_params(axis="y", rotation=0, labelsize=9)
    if taxa_por_exec:
        titulo = ('Qualidade Efetiva (% Bom × Taxa de Completude) por IAG × Categoria\n'
                  'Taxa de completude calculada por execução')
    else:
        titulo = '% média de métricas CK classificadas como "Bom"  -  IAG × Categoria'
    fig.suptitle(titulo, y=1.02)
    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


def grafico_estabilidade(df_estab, caminho):
    # IAGs com dados insuficientes (menos de 2 sistemas elegiveis) ficam de fora
    base = df_estab.dropna(subset=["DesvioPadrao"]).sort_values("DesvioPadrao")
    excluidas = df_estab[df_estab["DesvioPadrao"].isna()]["IAG"].tolist()

    if base.empty:
        print("[aviso] estabilidade: nenhuma IAG com dados suficientes; grafico nao gerado.")
        return

    plt.figure(figsize=(9, 5.5))
    cores = ["#27ae60" if v < 5 else "#f39c12" if v < 15 else "#c0392b"
             for v in base["DesvioPadrao"]]
    plt.barh(base["IAG"], base["DesvioPadrao"], color=cores)
    for i, (v, t, n) in enumerate(zip(base["DesvioPadrao"],
                                       base["Tendencia_E3_E1"],
                                       base["N_sistemas_elegiveis"])):
        t_txt = f"{t:+.1f}" if pd.notna(t) else "n/d"
        plt.text(v + 0.3, i, f"σ={v:.1f}  |  Δ_E3-E1={t_txt}  |  n={int(n)} sist.",
                 va="center", fontsize=9)
    plt.xlabel('Desvio-padrão médio entre execuções (por sistema, depois agregado)')
    titulo = "Estabilidade temporal por IAG (menor σ = mais estável)"
    if excluidas:
        titulo += f"\nExcluídas por dados insuficientes: {', '.join(excluidas)}"
    plt.title(titulo)
    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


# -----------------------------------------------------------------------------
# VISUALIZACOES 3-PAINEIS POR CATEGORIA
# -----------------------------------------------------------------------------

def heatmap_categoria_3paineis(df, categoria, caminho, taxa_agregada=None):
    """Heatmap 3-paineis Bom/Regular/Ruim por categoria.

    Quando taxa_agregada eh fornecido (dict {iag -> taxa 0..1}), cada coluna
    (IAG) eh multiplicada pela respectiva taxa de completude. Os valores
    passam a ser "efetivos" (ponderados pela confiabilidade da IAG).
    """
    sub = df[df["Categoria"] == categoria]
    if sub.empty:
        return
    agg = (sub.groupby(["Metrica", "IAG"])[["Bom_%", "Regular_%", "Ruim_%"]]
           .mean().round(1).reset_index())

    n_metricas = sub["Metrica"].nunique()
    altura = max(5, n_metricas * 0.8)
    fig, axes = plt.subplots(1, 3, figsize=(20, altura))
    cmaps = {"Bom_%": "Greens", "Regular_%": "YlOrBr", "Ruim_%": "Reds"}
    titulos = {"Bom_%": "Avaliação: Bom", "Regular_%": "Avaliação: Regular",
               "Ruim_%": "Avaliação: Ruim"}

    for ax, nivel in zip(axes, ["Bom_%", "Regular_%", "Ruim_%"]):
        pivot = agg.pivot(index="Metrica", columns="IAG", values=nivel)
        if taxa_agregada:
            for iag in pivot.columns:
                pivot[iag] = pivot[iag] * taxa_agregada.get(iag, 0.0)
        sns.heatmap(pivot, annot=True, fmt=".1f", cmap=cmaps[nivel],
                    vmin=0, vmax=100, ax=ax,
                    cbar_kws={"label": "Percentual efetivo (%)" if taxa_agregada else "Porcentagem (%)"},
                    linewidths=0.3, linecolor="white")
        ax.set_title(titulos[nivel], fontsize=12)
        ax.set_xlabel("Modelos")
        ax.set_ylabel("Métricas" if nivel == "Bom_%" else "")
        # Rotacao maior (45) e alinhamento a direita para evitar sobreposicao
        ax.tick_params(axis="x", rotation=45)
        plt.setp(ax.get_xticklabels(), ha="right", rotation_mode="anchor")
        ax.tick_params(axis="y", rotation=0)

    sufixo = " (efetivo, ponderado pela taxa de completude)" if taxa_agregada else ""
    fig.suptitle(f"Métricas de {categoria} - Média de sistemas e execuções{sufixo}",
                 y=1.00, fontsize=13, fontweight="bold")
    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


def heatmap_tamanho_consolidado(df, caminho, taxa_agregada=None):
    """Mesma logica do heatmap_categoria_3paineis, mas consolidando todas as
    metricas das 4 sub-categorias de Tamanho num unico grafico."""
    sub = df[df["Categoria"].str.startswith("Tamanho")]
    if sub.empty:
        return
    agg = (sub.groupby(["Metrica", "IAG"])[["Bom_%", "Regular_%", "Ruim_%"]]
           .mean().round(1).reset_index())

    n_metricas = sub["Metrica"].nunique()
    altura = max(7, n_metricas * 0.4)
    fig, axes = plt.subplots(1, 3, figsize=(22, altura))
    cmaps = {"Bom_%": "Greens", "Regular_%": "YlOrBr", "Ruim_%": "Reds"}
    titulos = {"Bom_%": "Avaliação: Bom", "Regular_%": "Avaliação: Regular",
               "Ruim_%": "Avaliação: Ruim"}

    for ax, nivel in zip(axes, ["Bom_%", "Regular_%", "Ruim_%"]):
        pivot = agg.pivot(index="Metrica", columns="IAG", values=nivel)
        if taxa_agregada:
            for iag in pivot.columns:
                pivot[iag] = pivot[iag] * taxa_agregada.get(iag, 0.0)
        sns.heatmap(pivot, annot=True, fmt=".1f", cmap=cmaps[nivel],
                    vmin=0, vmax=100, ax=ax,
                    cbar_kws={"label": "Percentual efetivo (%)" if taxa_agregada else "Porcentagem (%)"},
                    linewidths=0.3, linecolor="white",
                    annot_kws={"size": 8})
        ax.set_title(titulos[nivel], fontsize=12)
        ax.set_xlabel("Modelos")
        ax.set_ylabel("Métricas" if nivel == "Bom_%" else "")
        ax.tick_params(axis="x", rotation=45)
        plt.setp(ax.get_xticklabels(), ha="right", rotation_mode="anchor")
        ax.tick_params(axis="y", labelsize=8)

    sufixo = " (efetivo, ponderado pela taxa de completude)" if taxa_agregada else ""
    fig.suptitle(f"Métricas de Tamanho e Complexidade (consolidado) - Média de sistemas e execuções{sufixo}",
                 y=1.00, fontsize=13, fontweight="bold")
    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


# -----------------------------------------------------------------------------
# MAIN
# -----------------------------------------------------------------------------

def main():
    os.makedirs(PASTA_SAIDA, exist_ok=True)
    configurar_plot()

    print(">>> Lendo arquivos (3 execucoes x 8 sistemas x 7 IAGs) ...")
    df_long, df_excl = carregar_todos_dados(EXECUCOES, PASTAS, IAGS)
    print(f"    OK - {len(df_long):,} linhas carregadas (SOMENTE codigo completo)")
    print(f"    IAGs:      {sorted(df_long['IAG'].unique())}")
    print(f"    Sistemas:  {sorted(df_long['Sistema'].unique())}")
    print(f"    Execucoes: {sorted(df_long['Execucao'].unique())}")

    n_completo = df_long.groupby(["Execucao", "Sistema", "IAG"]).ngroups
    print(f"    Casos COMPLETOS na analise: {n_completo}")
    if not df_excl.empty:
        n_nf = int((df_excl["Tipo"] == "NAO_FUNCIONOU").sum())
        n_pa = int((df_excl["Tipo"] == "PARCIAL").sum())
        print(f"    Exclusoes: {len(df_excl)} combinacao(oes) "
              f"({n_nf} NAO_FUNCIONOU + {n_pa} PARCIAL)")

    print("\n>>> Calculando resumos e estatisticas (somente codigo COMPLETO) ...")
    df_geral    = media_geral_por_iag(df_long)
    df_estab    = estabilidade_por_iag(df_long)
    df_friedman = teste_friedman_por_iag(df_long)
    df_rel      = reliability_por_iag(df_long, df_excl, EXECUCOES, PASTAS, IAGS)

    # Taxas de completude (para aplicar Qualidade Efetiva nos graficos)
    taxa_agregada, taxa_por_exec = calcular_taxas_completude(
        df_long, df_excl, EXECUCOES, PASTAS, IAGS
    )

    # df ponderado pela taxa AGREGADA: cada Bom_% multiplicado pela taxa da
    # respectiva IAG. Usado em metricas/graficos que ja sao agregados (estabilidade).
    df_long_efetivo = df_long.copy()
    df_long_efetivo["Bom_%"] = df_long_efetivo.apply(
        lambda r: r["Bom_%"] * taxa_agregada.get(r["IAG"], 0.0), axis=1
    )
    df_estab_efetivo = estabilidade_por_iag(df_long_efetivo)

    print("\n--- Media geral por IAG (somente codigo COMPLETO) ---")
    print(df_geral.to_string(index=False))
    print("\n--- Confiabilidade (taxa de codigo completo) + qualidade por IAG ---")
    print(df_rel.to_string(index=False))
    print("\n--- Estabilidade temporal (ordenada por desvio-padrao) ---")
    print(df_estab.to_string(index=False))
    print("\n--- Teste de Friedman por IAG ---")
    print(df_friedman.to_string(index=False))

    print("\n>>> Gerando graficos gerais ...")
    # Barras empilhadas: usa taxa POR EXECUCAO
    grafico_barras_empilhadas (df_long, os.path.join(PASTA_SAIDA, "02_barras_empilhadas.png"),
                               taxa_por_exec=taxa_por_exec)
    # Heatmap por execucao: gera DUAS versoes (puro + efetivo)
    heatmap_por_execucao      (df_long, os.path.join(PASTA_SAIDA, "03_heatmap_por_execucao.png"))
    heatmap_por_execucao      (df_long, os.path.join(PASTA_SAIDA, "03b_heatmap_por_execucao_efetivo.png"),
                               taxa_por_exec=taxa_por_exec)
    # Estabilidade: calculada sobre Bom% ja ponderado pela taxa AGREGADA
    grafico_estabilidade      (df_estab_efetivo, os.path.join(PASTA_SAIDA, "05_estabilidade.png"))
    grafico_reliability       (df_rel,   os.path.join(PASTA_SAIDA, "05b_confiabilidade_vs_qualidade.png"))
    grafico_qualidade_efetiva (df_rel,   os.path.join(PASTA_SAIDA, "05c_qualidade_efetiva.png"))
    grafico_qualidade_efetiva_solo(df_rel, os.path.join(PASTA_SAIDA, "05d_qualidade_efetiva_solo.png"))

    print(">>> Gerando heatmaps 3-paineis (Bom/Regular/Ruim) por categoria ...")
    mapa_categorias = [
        ("Acoplamento", "06_categoria_acoplamento.png"),
        ("Coesão",      "07_categoria_coesao.png"),
        ("Herança",     "08_categoria_heranca.png"),
        ("Ocultação",   "09_categoria_ocultacao.png"),
        ("Tamanho 1",   "10_categoria_tamanho1.png"),
        ("Tamanho 2",   "11_categoria_tamanho2.png"),
        ("Tamanho 3",   "12_categoria_tamanho3.png"),
        ("Tamanho 4",   "13_categoria_tamanho4.png"),
    ]
    # Heatmaps por categoria: usa taxa AGREGADA
    for cat, fname in mapa_categorias:
        heatmap_categoria_3paineis(df_long, cat, os.path.join(PASTA_SAIDA, fname),
                                   taxa_agregada=taxa_agregada)
    heatmap_tamanho_consolidado(df_long, os.path.join(PASTA_SAIDA, "14_tamanho_consolidado.png"),
                                taxa_agregada=taxa_agregada)

    print(f"\n[OK] Concluido. Tudo foi salvo em: {os.path.abspath(PASTA_SAIDA)}")


if __name__ == "__main__":
    main()
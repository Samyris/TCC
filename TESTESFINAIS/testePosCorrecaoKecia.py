# -*- coding: utf-8 -*-
"""
=============================================================================
 Analise Temporal Quantitativa das Metricas CK por IAG
 TCC - Samyris
=============================================================================

Le os arquivos de metricas CK gerados em:
    <base_execucao>/<sistema>/ResultadosCK/<IAG>/resultados_formatados.txt

Para cada uma das 3 execucoes, 8 sistemas e 7 IAGs = 168 arquivos no total.

Combinacoes (IAG, Sistema) onde a IAG nao funcionou (nao compilou, nao
gerou codigo, etc.) sao MARCADAS no arquivo correspondente com a linha
NAO_FUNCIONOU em qualquer posicao. Esses casos sao EXCLUIDOS das medias
e reportados nos prints do console.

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
    "Gemini", "GeminiPlus", "GitHubCopilot",
]

CATEGORIAS = {
    "coesao":      "Coesao",
    "acoplamento": "Acoplamento",
    "tamanho1":    "Tamanho 1",
    "tamanho2":    "Tamanho 2",
    "tamanho3":    "Tamanho 3",
    "tamanho4":    "Tamanho 4",
    "ocultacao":   "Ocultacao",
    "heranca":     "Heranca",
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

    Sao EXCLUIDOS da analise APENAS os casos NAO_FUNCIONOU, isto e, em que o
    codigo nao chegou nem a compilar (ou nao foi gerado). Nesses casos nao ha
    software algum a ser avaliado pelas metricas CK.

    Os casos PARCIAL (codigo compilou, mas cumpriu apenas parcialmente os
    requisitos) SAO MANTIDOS na analise: o codigo existe e pode ser avaliado
    estruturalmente. Eles ficam apenas marcados com Status = "Parcial" em
    df_long, o que permite, se desejado, distingui-los nos relatos.
    """
    todos = []
    ausentes = []
    nao_funcionou = []
    total_esperado = len(execucoes) * len(pastas) * len(iags)
    print(f"  Esperado: {total_esperado} arquivos "
          f"({len(execucoes)} exec x {len(pastas)} sistemas x {len(iags)} IAGs)")

    for exec_num, base in execucoes.items():
        n_lidos = 0
        n_nf = 0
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
                # (nao compilou / nao foi gerado: nao ha codigo a avaliar)
                if resultado is NAO_FUNCIONOU_SENTINEL:
                    nao_funcionou.append({
                        "Execucao": exec_num,
                        "Sistema":  sistema,
                        "IAG":      iag,
                        "Motivo":   "Codigo nao compilou ou nao foi gerado (NAO_FUNCIONOU)",
                        "Caminho":  caminho,
                    })
                    n_nf += 1
                    continue

                if resultado.empty:
                    print(f"  [aviso] arquivo vazio/sem parse: {caminho}")
                    continue

                # Casos PARCIAL sao mantidos (codigo existe e compila); apenas
                # carregam Status = "Parcial" em df_long.
                resultado["Execucao"] = exec_num
                resultado["Sistema"]  = sistema
                resultado["IAG"]      = iag
                todos.append(resultado)
                n_lidos += 1

        sufixo_nf = f"  ({n_nf} marcados NAO_FUNCIONOU)" if n_nf else ""
        print(f"  Execucao {exec_num}: {n_lidos}/{len(pastas)*len(iags)} arquivos lidos{sufixo_nf}")

    if nao_funcionou:
        print(f"\n  [INFO] {len(nao_funcionou)} combinacao(oes) excluida(s) da analise (NAO_FUNCIONOU):")
        for nf in nao_funcionou:
            print(f"    - E{nf['Execucao']}  {nf['IAG']:20s} / {nf['Sistema']}")

    if ausentes:
        print(f"\n  [INFO] {len(ausentes)} arquivo(s) ausente(s).")
        for a in ausentes[:10]:
            print(f"    - {a}")
        if len(ausentes) > 10:
            print(f"    ... e mais {len(ausentes) - 10}")

    if not todos:
        raise FileNotFoundError(
            "Nenhum arquivo lido com sucesso. Verifique os caminhos em EXECUCOES."
        )

    df_long = pd.concat(todos, ignore_index=True)
    df_excl = pd.DataFrame(nao_funcionou)
    return df_long, df_excl


# -----------------------------------------------------------------------------
# ANALISES QUANTITATIVAS
# -----------------------------------------------------------------------------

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
    por_exec = df.groupby(["IAG", "Execucao"])["Bom_%"].mean().unstack("Execucao")
    por_exec.columns = [f"E{c}_Bom_%" for c in por_exec.columns]
    por_exec["Media_3execs"]    = por_exec.mean(axis=1).round(2)
    cols_exec = [c for c in por_exec.columns if c.startswith("E")]
    por_exec["DesvioPadrao"]    = por_exec[cols_exec].std(axis=1).round(2)
    por_exec["CV_%"]            = (por_exec["DesvioPadrao"] / por_exec["Media_3execs"] * 100).round(2)
    por_exec["Tendencia_E3_E1"] = (
        por_exec.get("E3_Bom_%", np.nan) - por_exec.get("E1_Bom_%", np.nan)
    ).round(2)
    return por_exec.reset_index().sort_values("DesvioPadrao")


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
# CONFIABILIDADE (FUNCIONAMENTO) + QUALIDADE ESTRUTURAL
#
# Os casos NAO_FUNCIONOU (codigo nao compilou) sao excluidos de df_long.
# Os casos PARCIAL (codigo compilou, requisitos parcialmente atendidos)
# PERMANECEM na analise e ficam marcados com Status = "Parcial".
#
# Aqui reportamos, por IAG:
#   - quantos casos foram completos (Sim) vs parciais (Parcial);
#   - a taxa de compilacao (Sim + Parcial gerados / total);
#   - a qualidade estrutural media (Bom%) sobre todos os casos avaliados.
# -----------------------------------------------------------------------------

def reliability_por_iag(df_long, df_excl, execucoes, pastas, iags):
    """Confiabilidade (compilacao) e qualidade estrutural por IAG.

    Para cada IAG, sobre o total de tentativas (execucoes x sistemas):
      - N_Sim           : tentativas com codigo completo
      - N_Parcial       : tentativas com codigo parcial (mantidas na analise)
      - N_avaliado      : N_Sim + N_Parcial (entram nas metricas CK)
      - N_NAO_FUNCIONOU : tentativas sem codigo compilavel (excluidas)
      - N_ausente       : arquivos nao encontrados
      - Taxa_compilacao_% : N_avaliado / N_total
      - Bom_%           : media de "Bom" sobre os casos avaliados (Sim + Parcial)
    """
    n_total = len(execucoes) * len(pastas)

    resultados = []
    for iag in iags:
        sub = df_long[df_long["IAG"] == iag]
        n_avaliado = sub.groupby(["Execucao", "Sistema"]).ngroups

        if "Status" in sub.columns and not sub.empty:
            status_celula = sub.groupby(["Execucao", "Sistema"])["Status"].first()
            n_sim     = int((status_celula == "Sim").sum())
            n_parcial = int((status_celula == "Parcial").sum())
        else:
            n_sim, n_parcial = n_avaliado, 0

        n_nf = 0
        if df_excl is not None and not df_excl.empty:
            n_nf = int((df_excl["IAG"] == iag).sum())

        n_aus = max(0, n_total - n_avaliado - n_nf)

        taxa_compilacao = (n_avaliado / n_total * 100) if n_total else 0.0
        bom = sub["Bom_%"].mean() if not sub.empty else np.nan

        resultados.append({
            "IAG":                iag,
            "N_total":            n_total,
            "N_Sim":              n_sim,
            "N_Parcial":          n_parcial,
            "N_avaliado":         n_avaliado,
            "N_NAO_FUNCIONOU":    n_nf,
            "N_ausente":          n_aus,
            "Taxa_compilacao_%":  round(taxa_compilacao, 1),
            "Bom_%":              round(bom, 1) if not np.isnan(bom) else np.nan,
        })

    return (pd.DataFrame(resultados)
            .sort_values(["Bom_%", "Taxa_compilacao_%"], ascending=[False, False])
            .reset_index(drop=True))


def reliability_por_iag_execucao(df_long, df_excl, execucoes, pastas, iags):
    """Versao da confiabilidade/qualidade desagregada por execucao."""
    n_total_por_exec = len(pastas)

    resultados = []
    for exec_num in execucoes:
        for iag in iags:
            sub = df_long[(df_long["IAG"] == iag) & (df_long["Execucao"] == exec_num)]
            n_avaliado = sub.groupby("Sistema").ngroups

            if "Status" in sub.columns and not sub.empty:
                status_celula = sub.groupby("Sistema")["Status"].first()
                n_sim     = int((status_celula == "Sim").sum())
                n_parcial = int((status_celula == "Parcial").sum())
            else:
                n_sim, n_parcial = n_avaliado, 0

            n_nf = 0
            if df_excl is not None and not df_excl.empty:
                n_nf = int(((df_excl["IAG"] == iag) &
                            (df_excl["Execucao"] == exec_num)).sum())

            n_aus = max(0, n_total_por_exec - n_avaliado - n_nf)

            taxa_compilacao = (n_avaliado / n_total_por_exec * 100) if n_total_por_exec else 0.0
            bom = sub["Bom_%"].mean() if not sub.empty else np.nan

            resultados.append({
                "IAG":                iag,
                "Execucao":           exec_num,
                "N_Sim":              n_sim,
                "N_Parcial":          n_parcial,
                "N_avaliado":         n_avaliado,
                "N_NAO_FUNCIONOU":    n_nf,
                "N_ausente":          n_aus,
                "Taxa_compilacao_%":  round(taxa_compilacao, 1),
                "Bom_%":              round(bom, 1) if not np.isnan(bom) else np.nan,
            })

    return (pd.DataFrame(resultados)
            .sort_values(["Execucao", "Bom_%", "Taxa_compilacao_%"],
                         ascending=[True, False, False])
            .reset_index(drop=True))


def grafico_reliability(df_rel, caminho):
    """Dois paineis lado a lado por IAG:
       Esquerda -> Taxa de compilacao (%) - confiabilidade (codigo gerado/compilavel)
       Direita  -> Qualidade estrutural media (Bom%) sobre os casos avaliados
    """
    base = df_rel.sort_values("Taxa_compilacao_%", ascending=True)
    iags = base["IAG"].tolist()
    y = np.arange(len(iags))

    fig, (ax1, ax2) = plt.subplots(
        1, 2, figsize=(14, max(4.5, len(iags) * 0.75)), sharey=True
    )

    # Painel 1: taxa de compilacao
    cores_taxa = ["#27ae60" if v >= 75 else "#f39c12" if v >= 50 else "#c0392b"
                  for v in base["Taxa_compilacao_%"]]
    ax1.barh(y, base["Taxa_compilacao_%"], color=cores_taxa)
    for i, (v, n_a, n_t) in enumerate(zip(
        base["Taxa_compilacao_%"], base["N_avaliado"], base["N_total"]
    )):
        ax1.text(v + 1, i, f"{v:.0f}%  ({n_a}/{n_t})", va="center", fontsize=8)
    ax1.set_yticks(y)
    ax1.set_yticklabels(iags)
    ax1.set_xlim(0, 110)
    ax1.set_xlabel("% de tentativas com codigo compilavel")
    ax1.set_title("Confiabilidade: geracao de codigo compilavel")

    # Painel 2: qualidade estrutural media
    ax2.barh(y, base["Bom_%"].fillna(0), color="#2c7fb8")
    for i, (v, n_s, n_p) in enumerate(zip(
        base["Bom_%"], base["N_Sim"], base["N_Parcial"]
    )):
        if pd.notna(v):
            ax2.text(v + 1, i, f"{v:.1f}%  (Sim={n_s}, Parc={n_p})",
                     va="center", fontsize=8)
        else:
            ax2.text(2, i, "sem dados", va="center", fontsize=8, color="#888")
    ax2.set_xlim(0, 130)
    ax2.set_xlabel('% de metricas "Bom" (casos avaliados)')
    ax2.set_title("Qualidade estrutural media")

    fig.suptitle("Confiabilidade vs Qualidade Estrutural por IAG", y=1.02, fontsize=13)
    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


# -----------------------------------------------------------------------------
# VISUALIZACOES GERAIS
# -----------------------------------------------------------------------------

def configurar_plot():
    sns.set_theme(style="whitegrid", context="notebook")
    plt.rcParams["axes.titlesize"] = 13
    plt.rcParams["axes.labelsize"] = 11
    plt.rcParams["figure.dpi"] = 110


def grafico_evolucao_temporal(df, caminho):
    sumario = df.groupby(["IAG", "Execucao"])["Bom_%"].mean().reset_index()
    plt.figure(figsize=(11, 6))
    sns.lineplot(data=sumario, x="Execucao", y="Bom_%",
                 hue="IAG", marker="o", linewidth=2.2)
    plt.title('Evolucao temporal da % media de metricas CK classificadas como "Bom"')
    plt.xlabel("Execucao")
    plt.ylabel('% media de metricas "Bom"')
    plt.xticks([1, 2, 3])
    plt.ylim(0, 100)
    plt.legend(bbox_to_anchor=(1.02, 1), loc="upper left", title="IAG")
    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


def grafico_barras_empilhadas(df, caminho):
    agg = df.groupby(["IAG", "Execucao"])[["Bom_%", "Regular_%", "Ruim_%"]].mean()
    fig, ax = plt.subplots(figsize=(13, 6.5))
    iags = sorted(df["IAG"].unique())
    execs = [1, 2, 3]
    largura = 0.25
    x_base = np.arange(len(iags))
    cores = {"Bom_%": "#2ecc71", "Regular_%": "#f1c40f", "Ruim_%": "#e74c3c"}
    legenda = set()

    for i, e in enumerate(execs):
        x = x_base + (i - 1) * largura
        vb = [agg.loc[(iag, e), "Bom_%"]     if (iag, e) in agg.index else 0 for iag in iags]
        vr = [agg.loc[(iag, e), "Regular_%"] if (iag, e) in agg.index else 0 for iag in iags]
        vu = [agg.loc[(iag, e), "Ruim_%"]    if (iag, e) in agg.index else 0 for iag in iags]
        ax.bar(x, vb, largura, color=cores["Bom_%"],
               label="Bom" if "Bom" not in legenda else None)
        ax.bar(x, vr, largura, bottom=vb, color=cores["Regular_%"],
               label="Regular" if "Regular" not in legenda else None)
        ax.bar(x, vu, largura, bottom=np.array(vb) + np.array(vr),
               color=cores["Ruim_%"],
               label="Ruim" if "Ruim" not in legenda else None)
        legenda.update(["Bom", "Regular", "Ruim"])
        for xi in x:
            ax.text(xi, 102, f"E{e}", ha="center", va="bottom", fontsize=8, color="#444")

    ax.set_xticks(x_base)
    ax.set_xticklabels(iags, rotation=20, ha="right")
    ax.set_ylim(0, 110)
    ax.set_ylabel("% medio das metricas CK")
    ax.set_title("Composicao Bom / Regular / Ruim por IAG e Execucao")
    # Legenda FORA do grafico (abaixo), em uma linha unica, para nao cobrir as barras
    ax.legend(loc="upper center", bbox_to_anchor=(0.5, -0.15),
              ncol=3, frameon=True)
    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


def heatmap_por_execucao(df, caminho):
    fig, axes = plt.subplots(1, 3, figsize=(18, 5.5), sharey=True)
    for ax, e in zip(axes, [1, 2, 3]):
        sub = df[df["Execucao"] == e]
        if sub.empty:
            ax.set_title(f"Execucao {e} - sem dados")
            continue
        pivot = sub.pivot_table(index="IAG", columns="Categoria",
                                values="Bom_%", aggfunc="mean").round(0)
        sns.heatmap(pivot, annot=True, fmt=".0f", cmap="RdYlGn",
                    vmin=0, vmax=100, ax=ax, cbar_kws={"label": "% Bom"})
        ax.set_title(f"Execucao {e}")
        ax.set_xlabel("")
        ax.set_ylabel("")
        ax.tick_params(axis="x", rotation=30)
    fig.suptitle('% media de metricas CK classificadas como "Bom"  -  IAG x Categoria', y=1.02)
    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


def heatmap_delta(df_deltas, caminho):
    pivot = df_deltas.pivot_table(index="IAG", columns="Categoria",
                                  values="Delta_E3_E1", aggfunc="mean").round(1)
    plt.figure(figsize=(11, 6))
    sns.heatmap(pivot, annot=True, fmt=".1f", cmap="RdBu", center=0,
                vmin=-50, vmax=50, cbar_kws={"label": "Δ % Bom (E3 - E1)"})
    plt.title("Variacao da % Bom entre Execucao 1 e Execucao 3 (verde = melhorou)")
    plt.xlabel("")
    plt.ylabel("")
    plt.xticks(rotation=20)
    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


def grafico_estabilidade(df_estab, caminho):
    base = df_estab.sort_values("DesvioPadrao")
    plt.figure(figsize=(9, 5.5))
    cores = ["#27ae60" if v < 5 else "#f39c12" if v < 15 else "#c0392b"
             for v in base["DesvioPadrao"]]
    plt.barh(base["IAG"], base["DesvioPadrao"], color=cores)
    for i, (v, t) in enumerate(zip(base["DesvioPadrao"], base["Tendencia_E3_E1"])):
        plt.text(v + 0.3, i, f"σ={v:.1f}  |  Δ_E3-E1={t:+.1f}",
                 va="center", fontsize=9)
    plt.xlabel('Desvio-padrao da % "Bom" entre as 3 execucoes')
    plt.title("Estabilidade temporal por IAG (menor σ = mais estavel)")
    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


# -----------------------------------------------------------------------------
# VISUALIZACOES 3-PAINEIS POR CATEGORIA
# -----------------------------------------------------------------------------

def heatmap_categoria_3paineis(df, categoria, caminho):
    sub = df[df["Categoria"] == categoria]
    if sub.empty:
        return
    agg = (sub.groupby(["Metrica", "IAG"])[["Bom_%", "Regular_%", "Ruim_%"]]
           .mean().round(1).reset_index())

    n_metricas = sub["Metrica"].nunique()
    altura = max(5, n_metricas * 0.8)
    fig, axes = plt.subplots(1, 3, figsize=(20, altura))
    cmaps = {"Bom_%": "Greens", "Regular_%": "YlOrBr", "Ruim_%": "Reds"}
    titulos = {"Bom_%": "Avaliacao: Bom", "Regular_%": "Avaliacao: Regular",
               "Ruim_%": "Avaliacao: Ruim"}

    for ax, nivel in zip(axes, ["Bom_%", "Regular_%", "Ruim_%"]):
        pivot = agg.pivot(index="Metrica", columns="IAG", values=nivel)
        sns.heatmap(pivot, annot=True, fmt=".1f", cmap=cmaps[nivel],
                    vmin=0, vmax=100, ax=ax,
                    cbar_kws={"label": "Porcentagem (%)"},
                    linewidths=0.3, linecolor="white")
        ax.set_title(titulos[nivel], fontsize=12)
        ax.set_xlabel("Modelos")
        ax.set_ylabel("Metricas" if nivel == "Bom_%" else "")
        # Rotacao maior (45) e alinhamento a direita para evitar sobreposicao
        ax.tick_params(axis="x", rotation=45)
        plt.setp(ax.get_xticklabels(), ha="right", rotation_mode="anchor")
        ax.tick_params(axis="y", rotation=0)

    fig.suptitle(f"Metricas de {categoria} - Media de sistemas e execucoes",
                 y=1.00, fontsize=13, fontweight="bold")
    plt.tight_layout()
    plt.savefig(caminho, dpi=160, bbox_inches="tight")
    plt.close()


def heatmap_tamanho_consolidado(df, caminho):
    sub = df[df["Categoria"].str.startswith("Tamanho")]
    if sub.empty:
        return
    agg = (sub.groupby(["Metrica", "IAG"])[["Bom_%", "Regular_%", "Ruim_%"]]
           .mean().round(1).reset_index())

    n_metricas = sub["Metrica"].nunique()
    altura = max(7, n_metricas * 0.4)
    fig, axes = plt.subplots(1, 3, figsize=(22, altura))
    cmaps = {"Bom_%": "Greens", "Regular_%": "YlOrBr", "Ruim_%": "Reds"}
    titulos = {"Bom_%": "Avaliacao: Bom", "Regular_%": "Avaliacao: Regular",
               "Ruim_%": "Avaliacao: Ruim"}

    for ax, nivel in zip(axes, ["Bom_%", "Regular_%", "Ruim_%"]):
        pivot = agg.pivot(index="Metrica", columns="IAG", values=nivel)
        sns.heatmap(pivot, annot=True, fmt=".1f", cmap=cmaps[nivel],
                    vmin=0, vmax=100, ax=ax,
                    cbar_kws={"label": "Porcentagem (%)"},
                    linewidths=0.3, linecolor="white",
                    annot_kws={"size": 8})
        ax.set_title(titulos[nivel], fontsize=12)
        ax.set_xlabel("Modelos")
        ax.set_ylabel("Metricas" if nivel == "Bom_%" else "")
        ax.tick_params(axis="x", rotation=45)
        plt.setp(ax.get_xticklabels(), ha="right", rotation_mode="anchor")
        ax.tick_params(axis="y", labelsize=8)

    fig.suptitle("Metricas de Tamanho e Complexidade (consolidado) - Media de sistemas e execucoes",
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
    print(f"    OK - {len(df_long):,} linhas carregadas (codigo compilavel: Sim + Parcial)")
    print(f"    IAGs:      {sorted(df_long['IAG'].unique())}")
    print(f"    Sistemas:  {sorted(df_long['Sistema'].unique())}")
    print(f"    Execucoes: {sorted(df_long['Execucao'].unique())}")
    if "Status" in df_long.columns:
        n_parcial = (df_long.groupby(["Execucao", "Sistema", "IAG"])["Status"]
                     .first() == "Parcial").sum()
        print(f"    Casos PARCIAL (mantidos na analise): {int(n_parcial)}")
    if not df_excl.empty:
        print(f"    Exclusoes (NAO_FUNCIONOU): {len(df_excl)} combinacao(oes)")

    print("\n>>> Calculando resumos e estatisticas ...")
    df_geral    = media_geral_por_iag(df_long)
    df_deltas   = deltas_entre_execucoes(df_long)
    df_estab    = estabilidade_por_iag(df_long)
    df_friedman = teste_friedman_por_iag(df_long)
    df_rel      = reliability_por_iag(df_long, df_excl, EXECUCOES, PASTAS, IAGS)

    print("\n--- Media geral por IAG (exclui apenas NAO_FUNCIONOU) ---")
    print(df_geral.to_string(index=False))
    print("\n--- Confiabilidade (compilacao) + qualidade por IAG ---")
    print(df_rel.to_string(index=False))
    print("\n--- Estabilidade temporal (ordenada por desvio-padrao) ---")
    print(df_estab.to_string(index=False))
    print("\n--- Teste de Friedman por IAG ---")
    print(df_friedman.to_string(index=False))

    print("\n>>> Gerando graficos gerais ...")
    grafico_evolucao_temporal(df_long, os.path.join(PASTA_SAIDA, "01_evolucao_temporal.png"))
    grafico_barras_empilhadas (df_long, os.path.join(PASTA_SAIDA, "02_barras_empilhadas.png"))
    heatmap_por_execucao      (df_long, os.path.join(PASTA_SAIDA, "03_heatmap_por_execucao.png"))
    heatmap_delta             (df_deltas, os.path.join(PASTA_SAIDA, "04_heatmap_delta_E3_E1.png"))
    grafico_estabilidade      (df_estab, os.path.join(PASTA_SAIDA, "05_estabilidade.png"))
    grafico_reliability       (df_rel,   os.path.join(PASTA_SAIDA, "05b_confiabilidade_vs_qualidade.png"))

    print(">>> Gerando heatmaps 3-paineis (Bom/Regular/Ruim) por categoria ...")
    mapa_categorias = [
        ("Acoplamento", "06_categoria_acoplamento.png"),
        ("Coesao",      "07_categoria_coesao.png"),
        ("Heranca",     "08_categoria_heranca.png"),
        ("Ocultacao",   "09_categoria_ocultacao.png"),
        ("Tamanho 1",   "10_categoria_tamanho1.png"),
        ("Tamanho 2",   "11_categoria_tamanho2.png"),
        ("Tamanho 3",   "12_categoria_tamanho3.png"),
        ("Tamanho 4",   "13_categoria_tamanho4.png"),
    ]
    for cat, fname in mapa_categorias:
        heatmap_categoria_3paineis(df_long, cat, os.path.join(PASTA_SAIDA, fname))
    heatmap_tamanho_consolidado(df_long, os.path.join(PASTA_SAIDA, "14_tamanho_consolidado.png"))

    print(f"\n[OK] Concluido. Tudo foi salvo em: {os.path.abspath(PASTA_SAIDA)}")


if __name__ == "__main__":
    main()
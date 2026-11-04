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
e reportados em uma aba dedicada no Excel.

Produz tabelas (Excel), graficos (PNG) e um rascunho de texto (Markdown).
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
    """Le todos os arquivos. Retorna (df_long, df_exclusoes)."""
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
                if resultado is NAO_FUNCIONOU_SENTINEL:
                    nao_funcionou.append({
                        "Execucao": exec_num,
                        "Sistema":  sistema,
                        "IAG":      iag,
                        "Motivo":   "Marcado como NAO_FUNCIONOU no arquivo",
                        "Caminho":  caminho,
                    })
                    n_nf += 1
                    continue

                if resultado.empty:
                    print(f"  [aviso] arquivo vazio/sem parse: {caminho}")
                    continue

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
# RELIABILITY (TAXA DE FUNCIONAMENTO) - separa qualidade estrutural
# de confiabilidade, para evitar inflar a media excluindo as falhas
# -----------------------------------------------------------------------------

def reliability_por_iag(df_long, df_excl, execucoes, pastas, iags):
    """Reliability separando funcionalidade completa de funcionalidade parcial.

    Distinguimos:
      - 'Sim'        : codigo compilou + cumpriu plenamente os requisitos
      - 'Parcial'    : codigo compilou mas com requisitos parciais
                       (ex.: dados mocados, faltou tratar exception)
      - NAO_FUNCIONOU: codigo nao compilou ou nao foi gerado (excluido)

    Reporta DUAS taxas:
      - Taxa_compilacao_%       : (Sim + Parcial) / Total  -> 'gerou algo medivel'
      - Taxa_completude_%       : Sim / Total              -> 'gerou algo plenamente funcional'

    E TRES versoes da qualidade:
      - Bom_%_condicional       : media de Bom% sobre os casos que compilaram
      - Bom_%_efetivo_compilavel: Bom_% x taxa_compilacao
      - Bom_%_efetivo_completo  : Bom_% x taxa_completude  <-- combina qualidade
                                  estrutural + completude funcional
    """
    n_total = len(execucoes) * len(pastas)

    resultados = []
    for iag in iags:
        sub = df_long[df_long["IAG"] == iag]
        n_compilou = sub.groupby(["Execucao", "Sistema"]).ngroups

        # Status agregado por (Execucao, Sistema): se algum registro daquela
        # combinacao tem Status="Sim", considera Sim; se so Parcial, Parcial.
        # (Na pratica, o Status eh o mesmo para todas linhas da combinacao,
        # mas usar max() garante robustez)
        if "Status" in sub.columns and not sub.empty:
            status_por_celula = sub.groupby(["Execucao", "Sistema"])["Status"].first()
            n_completas = int((status_por_celula == "Sim").sum())
            n_parciais  = int((status_por_celula == "Parcial").sum())
        else:
            n_completas = n_compilou
            n_parciais  = 0

        n_nf = 0
        if df_excl is not None and not df_excl.empty:
            n_nf = int((df_excl["IAG"] == iag).sum())

        n_aus = max(0, n_total - n_compilou - n_nf)

        taxa_compilacao = (n_compilou / n_total * 100) if n_total else 0.0
        taxa_completude = (n_completas / n_total * 100) if n_total else 0.0

        bom_cond = sub["Bom_%"].mean() if not sub.empty else 0.0
        bom_efet_comp = bom_cond * (n_compilou / n_total) if n_total else 0.0
        bom_efet_full = bom_cond * (n_completas / n_total) if n_total else 0.0

        resultados.append({
            "IAG":                       iag,
            "N_total":                   n_total,
            "N_Sim":                     n_completas,
            "N_Parcial":                 n_parciais,
            "N_NAO_FUNCIONOU":           n_nf,
            "N_ausente":                 n_aus,
            "Taxa_compilacao_%":         round(taxa_compilacao, 1),
            "Taxa_completude_%":         round(taxa_completude, 1),
            "Bom_%_condicional":         round(bom_cond, 1),
            "Bom_%_efetivo_compilavel":  round(bom_efet_comp, 1),
            "Bom_%_efetivo_completo":    round(bom_efet_full, 1),
        })

    return (pd.DataFrame(resultados)
            .sort_values("Bom_%_efetivo_completo", ascending=False)
            .reset_index(drop=True))


def reliability_por_iag_execucao(df_long, df_excl, execucoes, pastas, iags):
    n_total_por_exec = len(pastas)

    resultados = []
    for exec_num in execucoes:
        for iag in iags:
            sub = df_long[(df_long["IAG"] == iag) & (df_long["Execucao"] == exec_num)]
            n_compilou = sub.groupby("Sistema").ngroups

            if "Status" in sub.columns and not sub.empty:
                status_por_celula = sub.groupby("Sistema")["Status"].first()
                n_completas = int((status_por_celula == "Sim").sum())
                n_parciais  = int((status_por_celula == "Parcial").sum())
            else:
                n_completas = n_compilou
                n_parciais  = 0

            n_nf = 0
            if df_excl is not None and not df_excl.empty:
                n_nf = int(((df_excl["IAG"] == iag) &
                            (df_excl["Execucao"] == exec_num)).sum())

            n_aus = max(0, n_total_por_exec - n_compilou - n_nf)

            taxa_comp = (n_compilou / n_total_por_exec * 100) if n_total_por_exec else 0.0
            taxa_full = (n_completas / n_total_por_exec * 100) if n_total_por_exec else 0.0

            bom_cond = sub["Bom_%"].mean() if not sub.empty else 0.0
            bom_efet_comp = bom_cond * (n_compilou / n_total_por_exec) if n_total_por_exec else 0.0
            bom_efet_full = bom_cond * (n_completas / n_total_por_exec) if n_total_por_exec else 0.0

            resultados.append({
                "IAG":                       iag,
                "Execucao":                  exec_num,
                "N_Sim":                     n_completas,
                "N_Parcial":                 n_parciais,
                "N_NAO_FUNCIONOU":           n_nf,
                "N_ausente":                 n_aus,
                "Taxa_compilacao_%":         round(taxa_comp, 1),
                "Taxa_completude_%":         round(taxa_full, 1),
                "Bom_%_condicional":         round(bom_cond, 1),
                "Bom_%_efetivo_compilavel":  round(bom_efet_comp, 1),
                "Bom_%_efetivo_completo":    round(bom_efet_full, 1),
            })

    return (pd.DataFrame(resultados)
            .sort_values(["Execucao", "Bom_%_efetivo_completo"], ascending=[True, False])
            .reset_index(drop=True))


def grafico_reliability(df_rel, caminho):
    """Tres barras horizontais por IAG:
       1. Bom% condicional (so onde compilou)
       2. Bom% efetivo compilavel (= cond x taxa_compilacao)
       3. Bom% efetivo completo   (= cond x taxa_completude) - mais penalizador
    """
    base = df_rel.sort_values("Bom_%_efetivo_completo", ascending=True)
    iags = base["IAG"].tolist()
    y = np.arange(len(iags))
    altura = 0.26

    # Calcula posicao maxima dos rotulos para nao serem cortados
    valor_max = max(
        base["Bom_%_condicional"].max(),
        base["Bom_%_efetivo_compilavel"].max(),
        base["Bom_%_efetivo_completo"].max(),
    )
    xlim_dir = max(100, valor_max * 1.35)

    fig, ax = plt.subplots(figsize=(13, max(5.5, len(iags) * 0.95)))
    ax.barh(y - altura, base["Bom_%_condicional"], altura,
            color="#9ecae1",
            label="Bom% condicional\n(somente onde compilou)")
    ax.barh(y,          base["Bom_%_efetivo_compilavel"], altura,
            color="#4292c6",
            label="Bom% efetivo compilavel\n(ponderado por taxa de compilacao)")
    ax.barh(y + altura, base["Bom_%_efetivo_completo"], altura,
            color="#08519c",
            label="Bom% efetivo completo\n(ponderado por funcionalidade completa)")

    for i, (cond, ef_c, ef_f, tx_c, tx_f) in enumerate(zip(
        base["Bom_%_condicional"], base["Bom_%_efetivo_compilavel"],
        base["Bom_%_efetivo_completo"],
        base["Taxa_compilacao_%"], base["Taxa_completude_%"]
    )):
        ax.text(cond + 0.5, i - altura, f"{cond:.1f}", va="center", fontsize=8)
        ax.text(ef_c + 0.5, i,
                f"{ef_c:.1f}  (compilou={tx_c:.0f}%)", va="center", fontsize=8)
        ax.text(ef_f + 0.5, i + altura,
                f"{ef_f:.1f}  (completo={tx_f:.0f}%)", va="center", fontsize=8)

    ax.set_yticks(y)
    ax.set_yticklabels(iags)
    ax.set_xlim(0, xlim_dir)
    ax.set_xlabel("% de metricas 'Bom'")
    ax.set_title("Qualidade estrutural condicional vs efetiva (compilacao vs completude)")

    # Legenda FORA da area do grafico (abaixo), em uma linha de 3 colunas,
    # para nao sobrepor as barras
    ax.legend(loc="upper center", bbox_to_anchor=(0.5, -0.12),
              ncol=3, fontsize=9, frameon=True)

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
# GERACAO DE TEXTO ACADEMICO POR CATEGORIA (PT-BR)
# -----------------------------------------------------------------------------

CONTEXTO_CATEGORIAS = {
    "Acoplamento": {
        "titulo": "Acoplamento",
        "intro": (
            "As métricas de acoplamento mensuram o grau de dependência entre as "
            "classes do sistema. Baixo acoplamento é desejável pois favorece a "
            "manutenção, a evolução e a reutilização dos módulos."
        ),
    },
    "Coesao": {
        "titulo": "Coesão",
        "intro": (
            "A coesão mensura o grau em que os elementos internos de uma classe "
            "colaboram para uma única responsabilidade. Alta coesão favorece a "
            "clareza, a manutenibilidade e o reuso, enquanto baixa coesão indica "
            "classes com responsabilidades mal delimitadas."
        ),
    },
    "Heranca": {
        "titulo": "Herança",
        "intro": (
            "As métricas de herança avaliam a profundidade e a forma como as "
            "hierarquias entre classes são construídas. Hierarquias rasas e bem "
            "delimitadas tendem a indicar uso adequado da herança, evitando "
            "complexidade desnecessária."
        ),
    },
    "Ocultacao": {
        "titulo": "Ocultação de Informações",
        "intro": (
            "As métricas de ocultação de informações refletem o grau de "
            "encapsulamento aplicado aos atributos e métodos das classes. Maior "
            "uso de membros privados sugere bom encapsulamento, reduzindo a "
            "exposição desnecessária de detalhes internos."
        ),
    },
    "Tamanho 1": {
        "titulo": "Tamanho e Complexidade - Parte 1",
        "intro": (
            "Esta primeira parte das métricas de tamanho concentra-se em "
            "indicadores estruturais amplos da classe (WMC, LOC) e na contagem "
            "de métodos por modificador de acesso e natureza."
        ),
    },
    "Tamanho 2": {
        "titulo": "Tamanho e Complexidade - Parte 2",
        "intro": (
            "A segunda parte das métricas de tamanho aborda a quantidade de "
            "campos (atributos) por modificador, além de elementos estruturais "
            "como classes anônimas e classes internas."
        ),
    },
    "Tamanho 3": {
        "titulo": "Tamanho e Complexidade - Parte 3",
        "intro": (
            "A terceira parte das métricas de tamanho refere-se a elementos "
            "léxicos do corpo das classes, como contagem de números, atribuições, "
            "literais, variáveis e palavras únicas."
        ),
    },
    "Tamanho 4": {
        "titulo": "Tamanho e Complexidade - Parte 4",
        "intro": (
            "A quarta parte das métricas de tamanho descreve a complexidade do "
            "fluxo de controle, com indicadores como quantidade de retornos, "
            "laços, comparações, blocos try/catch e profundidade de blocos "
            "aninhados."
        ),
    },
}


def gerar_rascunho_categoria(df, categoria):
    sub = df[df["Categoria"] == categoria]
    if sub.empty:
        return ""
    ctx = CONTEXTO_CATEGORIAS.get(categoria, {"titulo": categoria, "intro": ""})

    media_iag = (sub.groupby("IAG")["Bom_%"].mean().round(1)
                 .sort_values(ascending=False))
    melhor_iag = media_iag.index[0]
    pior_iag = media_iag.index[-1]

    media_metrica_bom = (sub.groupby("Metrica")["Bom_%"].mean().round(1)
                         .sort_values(ascending=False))
    media_metrica_ruim = (sub.groupby("Metrica")["Ruim_%"].mean().round(1)
                          .sort_values(ascending=False))
    media_metrica_reg = (sub.groupby("Metrica")["Regular_%"].mean().round(1)
                         .sort_values(ascending=False))
    melhor_metrica = media_metrica_bom.index[0]
    pior_metrica_ruim = media_metrica_ruim.index[0]
    pior_metrica_reg = media_metrica_reg.index[0]

    e1 = sub[sub["Execucao"] == 1].groupby("IAG")["Bom_%"].mean()
    e3 = sub[sub["Execucao"] == 3].groupby("IAG")["Bom_%"].mean()
    delta = (e3 - e1).dropna().sort_values(ascending=False).round(1)
    if len(delta) > 0:
        mais_melhorou, delta_melhor = delta.index[0], delta.iloc[0]
        mais_regrediu, delta_pior = delta.index[-1], delta.iloc[-1]
    else:
        mais_melhorou = mais_regrediu = "n/d"
        delta_melhor = delta_pior = 0.0

    por_exec = sub.groupby(["IAG", "Execucao"])["Bom_%"].mean().unstack("Execucao")
    if por_exec.shape[1] >= 2:
        desvios = por_exec.std(axis=1).round(2).sort_values()
        mais_estavel, sigma_estavel = desvios.index[0], desvios.iloc[0]
        menos_estavel, sigma_volatil = desvios.index[-1], desvios.iloc[-1]
    else:
        mais_estavel = menos_estavel = "n/d"
        sigma_estavel = sigma_volatil = 0.0

    media_geral_bom = sub["Bom_%"].mean()
    if media_geral_bom >= 75:
        nivel_qualit = "predominantemente positivo"
    elif media_geral_bom >= 55:
        nivel_qualit = "satisfatório, mas com pontos de atenção"
    else:
        nivel_qualit = "limitado, com fragilidades recorrentes"

    media_e1 = sub[sub["Execucao"] == 1]["Bom_%"].mean()
    media_e3 = sub[sub["Execucao"] == 3]["Bom_%"].mean()
    delta_geral = round(media_e3 - media_e1, 1)
    if delta_geral > 3:
        tendencia_geral = (
            f"observa-se uma tendência agregada de melhoria ({delta_geral:+.1f} p.p. "
            f"em métricas 'Bom' entre E1 e E3)"
        )
    elif delta_geral < -3:
        tendencia_geral = (
            f"observa-se uma tendência agregada de regressão ({delta_geral:+.1f} p.p. "
            f"em métricas 'Bom' entre E1 e E3)"
        )
    else:
        tendencia_geral = (
            f"o nível médio da categoria manteve-se estável entre as três execuções "
            f"(variação agregada de {delta_geral:+.1f} p.p.)"
        )

    ranking_str = ", ".join(f"{i} ({v:.1f}%)" for i, v in media_iag.items())

    texto = f"""### Métricas de {ctx['titulo']}

{ctx['intro']}

Os resultados obtidos para esta categoria, considerando-se a média das três
execuções e dos oito sistemas avaliados, apresentaram um cenário {nivel_qualit},
com {media_geral_bom:.1f}% das classificações na faixa "Bom" entre as IAGs avaliadas.
A ferramenta **{melhor_iag}** destacou-se positivamente, atingindo
{media_iag.iloc[0]:.1f}% de avaliações "Bom" na categoria, enquanto a
**{pior_iag}** obteve o resultado mais fraco, com {media_iag.iloc[-1]:.1f}% de
avaliações "Bom".

Em uma análise por métrica, **{melhor_metrica}** foi a mais consistentemente
bem avaliada ({media_metrica_bom.iloc[0]:.1f}% de "Bom" em média entre as IAGs,
sistemas e execuções), o que sugere que as ferramentas conseguem, de forma geral,
manter esse aspecto sob controle. Em contrapartida, a métrica **{pior_metrica_ruim}**
apresentou o maior percentual médio na faixa "Ruim" ({media_metrica_ruim.iloc[0]:.1f}%),
indicando um ponto recorrente de fragilidade dos códigos gerados nesta dimensão.

Sob a ótica da evolução temporal entre as três execuções, {tendencia_geral}.
Entre as IAGs, a **{mais_melhorou}** apresentou o maior ganho ({delta_melhor:+.1f} p.p.
em "Bom" entre E1 e E3), enquanto a **{mais_regrediu}** sofreu a maior queda
({delta_pior:+.1f} p.p.). Quanto à estabilidade ao longo do tempo, a ferramenta
**{mais_estavel}** apresentou o comportamento mais consistente nesta categoria
(desvio-padrão de {sigma_estavel:.2f} p.p. entre as execuções), enquanto a
**{menos_estavel}** exibiu maior oscilação (desvio-padrão de {sigma_volatil:.2f} p.p.).

**Síntese dos achados (conferência rápida):**

- IAG com melhor desempenho médio: **{melhor_iag}** ({media_iag.iloc[0]:.1f}% Bom)
- IAG com pior desempenho médio: **{pior_iag}** ({media_iag.iloc[-1]:.1f}% Bom)
- Ranking médio Bom% por IAG: {ranking_str}
- Métrica mais bem avaliada: **{melhor_metrica}** ({media_metrica_bom.iloc[0]:.1f}% Bom em média)
- Métrica com maior % Ruim: **{pior_metrica_ruim}** ({media_metrica_ruim.iloc[0]:.1f}% Ruim em média)
- Métrica com maior % Regular: **{pior_metrica_reg}** ({media_metrica_reg.iloc[0]:.1f}% Regular em média)
- IAG que mais melhorou (E3-E1): **{mais_melhorou}** ({delta_melhor:+.1f} p.p.)
- IAG que mais regrediu (E3-E1): **{mais_regrediu}** ({delta_pior:+.1f} p.p.)
- IAG mais estável entre execuções: **{mais_estavel}** (σ = {sigma_estavel:.2f} p.p.)
- IAG menos estável entre execuções: **{menos_estavel}** (σ = {sigma_volatil:.2f} p.p.)
- Tendência agregada E1 → E3: {delta_geral:+.1f} p.p. em "Bom"
"""
    return texto


def _gerar_sintese_final(df, df_excl):
    geral = (df.groupby("IAG")[["Bom_%", "Regular_%", "Ruim_%"]]
             .mean().round(1).sort_values("Bom_%", ascending=False))
    e1 = df[df["Execucao"] == 1].groupby("IAG")["Bom_%"].mean()
    e3 = df[df["Execucao"] == 3].groupby("IAG")["Bom_%"].mean()
    delta = (e3 - e1).round(1).sort_values(ascending=False)

    media_cat = df.groupby("Categoria")["Bom_%"].mean().sort_values()
    cat_critica = media_cat.index[0]
    cat_forte = media_cat.index[-1]

    melhor_iag = geral.index[0]
    pior_iag = geral.index[-1]
    iag_mais_melhorou = delta.index[0]
    iag_mais_regrediu = delta.index[-1]
    rank_str = ", ".join(f"{i} ({v:.1f}%)" for i, v in geral["Bom_%"].items())

    # Bloco extra mencionando exclusoes, se houver
    bloco_exclusoes = ""
    if df_excl is not None and not df_excl.empty:
        lista_exc = ", ".join(
            f"{r['IAG']}/{r['Sistema']} (E{r['Execucao']})"
            for _, r in df_excl.iterrows()
        )
        bloco_exclusoes = (
            f"\n\n**Nota metodológica.** Foram excluídas das médias as seguintes "
            f"combinações em que a IAG não gerou código compilável/funcional para "
            f"o respectivo sistema: {lista_exc}. Para essas combinações, não havia "
            f"código a ser avaliado pelas métricas estruturais, motivo pelo qual "
            f"o caso foi tratado como dado faltante em vez de ser computado como "
            f"`0% Bom`."
        )

    return f"""## Síntese Geral dos Resultados

Considerando-se o conjunto das oito categorias de métricas CK, dos oito sistemas
avaliados e da média das três execuções do experimento, a ferramenta
**{melhor_iag}** apresentou o melhor resultado agregado, com {geral.iloc[0,0]:.1f}%
das métricas classificadas como "Bom". Em contrapartida, a **{pior_iag}** obteve
o pior resultado agregado ({geral.iloc[-1,0]:.1f}% Bom).

A análise por categoria revelou que a dimensão **{cat_forte}** foi aquela em que
as IAGs apresentaram, em média, o melhor desempenho ({media_cat.iloc[-1]:.1f}%
de "Bom"), enquanto a categoria **{cat_critica}** concentrou as maiores fragilidades
({media_cat.iloc[0]:.1f}% de "Bom"), constituindo o principal ponto de atenção
do estudo.

Sob a perspectiva temporal, a evolução entre a primeira e a terceira execução
foi heterogênea entre as ferramentas: a **{iag_mais_melhorou}** apresentou o
maior aprimoramento ({delta.iloc[0]:+.1f} p.p. em "Bom"), enquanto a
**{iag_mais_regrediu}** regrediu ({delta.iloc[-1]:+.1f} p.p.). Tal heterogeneidade
reforça a constatação de que o distanciamento temporal não garante,
isoladamente, melhoria automática da qualidade estrutural do código gerado.{bloco_exclusoes}

**Síntese dos achados (conferência rápida):**

- Ranking agregado (% Bom médio): {rank_str}
- Categoria mais bem avaliada: **{cat_forte}** ({media_cat.iloc[-1]:.1f}% Bom)
- Categoria mais crítica: **{cat_critica}** ({media_cat.iloc[0]:.1f}% Bom)
- IAG que mais evoluiu E1 → E3: **{iag_mais_melhorou}** ({delta.iloc[0]:+.1f} p.p.)
- IAG que mais regrediu E1 → E3: **{iag_mais_regrediu}** ({delta.iloc[-1]:+.1f} p.p.)
- Combinações IAG/Sistema excluídas (NAO_FUNCIONOU): {len(df_excl) if df_excl is not None else 0}
"""


def gerar_documento_rascunhos(df, df_excl, df_rel, caminho_md):
    ordem = ["Acoplamento", "Coesao", "Heranca", "Ocultacao",
             "Tamanho 1", "Tamanho 2", "Tamanho 3", "Tamanho 4"]
    cabecalho = (
        "# Rascunho da Seção de Resultados - Métricas CK\n\n"
        "Documento gerado automaticamente a partir das três execuções dos\n"
        "experimentos com as IAGs (8 sistemas × 7 IAGs × 3 execuções).\n"
        "Cada subseção apresenta um **texto corrido** em estilo acadêmico\n"
        "e uma lista de **bullets de conferência**.\n\n"
        "Edite/adapte o conteúdo conforme necessário antes de incluir no TCC.\n\n"
        "---\n\n## Análise por Categoria de Métricas CK\n\n"
    )
    blocos = [cabecalho]
    for cat in ordem:
        if cat in df["Categoria"].unique():
            blocos.append(gerar_rascunho_categoria(df, cat))
            blocos.append("\n---\n\n")
    blocos.append(_gerar_secao_reliability(df_rel, df_excl))
    blocos.append("\n---\n\n")
    blocos.append(_gerar_sintese_final(df, df_excl))
    with open(caminho_md, "w", encoding="utf-8") as f:
        f.write("".join(blocos))


def _gerar_secao_reliability(df_rel, df_excl):
    """Gera a secao 'Confiabilidade vs Qualidade Estrutural' do TCC."""
    if df_rel is None or df_rel.empty:
        return ""

    top_efet = df_rel.iloc[0]
    pior_efet = df_rel.iloc[-1]
    melhor_taxa_full = df_rel.sort_values("Taxa_completude_%", ascending=False).iloc[0]
    pior_taxa_full   = df_rel.sort_values("Taxa_completude_%", ascending=True).iloc[0]

    df_rel = df_rel.assign(_gap=df_rel["Bom_%_condicional"] - df_rel["Bom_%_efetivo_completo"])
    iag_mais_inflado = df_rel.sort_values("_gap", ascending=False).iloc[0]

    linhas = []
    for _, r in df_rel.sort_values("Bom_%_efetivo_completo", ascending=False).iterrows():
        linhas.append(
            f"| {r['IAG']} | {r['N_Sim']}/{r['N_total']} "
            f"| {r['N_Parcial']}/{r['N_total']} "
            f"| {r['Taxa_completude_%']:.1f}% "
            f"| {r['Bom_%_condicional']:.1f}% "
            f"| {r['Bom_%_efetivo_completo']:.1f}% |"
        )
    tabela = (
        "| IAG | Funcionou Pleno (Sim) | Funcionou Parcial | Taxa de Completude | Bom% condicional | Bom% efetivo completo |\n"
        "| --- | --- | --- | --- | --- | --- |\n"
        + "\n".join(linhas)
    )

    bloco_inflado = ""
    if iag_mais_inflado["_gap"] > 5:
        bloco_inflado = (
            f"\n\nDestaca-se especialmente o caso da ferramenta "
            f"**{iag_mais_inflado['IAG']}**, cuja qualidade condicional "
            f"({iag_mais_inflado['Bom_%_condicional']:.1f}%) parece atrativa, mas, "
            f"quando ponderada pela taxa de completude funcional "
            f"({iag_mais_inflado['Taxa_completude_%']:.1f}%), recua para "
            f"{iag_mais_inflado['Bom_%_efetivo_completo']:.1f}% de Bom efetivo completo. "
            f"Esse tipo de discrepância evidencia uma limitação relevante da análise "
            f"baseada exclusivamente em métricas CK: códigos parcialmente funcionais "
            f"— como aqueles que retornam dados mocados em vez de implementar a lógica "
            f"completa — frequentemente apresentam estrutura mais simples (menor LOC, "
            f"WMC e número de atributos), o que pode mascarar uma qualidade estrutural "
            f"aparentemente superior sobre código que, na prática, não cumpre os "
            f"requisitos funcionais especificados."
        )

    return f"""## Confiabilidade e Qualidade Estrutural

A análise estrutural apresentada nas seções anteriores considera todas as
combinações IAG × Sistema × Execução em que houve geração de código compilável,
incluindo casos em que o software cumpriu apenas parcialmente os requisitos
especificados (por exemplo, exibindo dados mocados em vez de implementar a
persistência). Para uma comparação metodologicamente justa entre as ferramentas,
é necessário **separar duas dimensões distintas de desempenho**: (i) a *qualidade
estrutural condicional*, ou seja, quão boas são as métricas CK quando o código
existe e compila; e (ii) a *completude funcional*, definida como a proporção
de tentativas em que a ferramenta cumpriu *plenamente* os requisitos do sistema
solicitado (status "Sim" da análise qualitativa).

É importante destacar uma limitação metodológica intrínseca às métricas CK
nesse contexto: por mensurarem características estruturais (linhas de código,
complexidade ciclomática, número de atributos, acoplamento), elas não distinguem
entre uma implementação completa e funcional e um *stub* que apenas compila e
retorna dados predefinidos. Em consequência, uma IAG que produz código simples
mas incompleto pode obter resultados artificialmente melhores nas métricas CK
do que uma IAG que produz implementações completas, porém estruturalmente mais
complexas.

A Tabela abaixo reporta, para cada IAG: o número de tentativas com funcionamento
pleno (Sim), com funcionamento parcial, a taxa de completude funcional, a
qualidade estrutural condicional (Bom% sobre todas as tentativas compiláveis)
e a qualidade efetiva completa, definida como `Bom% condicional × taxa de
completude`. Esta última penaliza ferramentas que produzem código incompleto,
oferecendo o critério mais conservador e adequado para conclusões de mérito
final entre as ferramentas.

{tabela}

Sob o critério da qualidade efetiva completa, a ferramenta **{top_efet['IAG']}**
apresentou o melhor desempenho global ({top_efet['Bom_%_efetivo_completo']:.1f}%
de Bom efetivo completo, com taxa de completude de {top_efet['Taxa_completude_%']:.1f}%),
enquanto a **{pior_efet['IAG']}** obteve o pior resultado
({pior_efet['Bom_%_efetivo_completo']:.1f}% de Bom efetivo completo, taxa de
completude de {pior_efet['Taxa_completude_%']:.1f}%). Em termos exclusivos de
funcionalidade completa, **{melhor_taxa_full['IAG']}** foi a mais bem-sucedida
em atender plenamente os requisitos ({melhor_taxa_full['Taxa_completude_%']:.1f}%
das tentativas) e **{pior_taxa_full['IAG']}** a menos bem-sucedida
({pior_taxa_full['Taxa_completude_%']:.1f}%).{bloco_inflado}

**Síntese dos achados (conferência rápida):**

- IAG com melhor qualidade efetiva completa: **{top_efet['IAG']}** ({top_efet['Bom_%_efetivo_completo']:.1f}%)
- IAG com pior qualidade efetiva completa: **{pior_efet['IAG']}** ({pior_efet['Bom_%_efetivo_completo']:.1f}%)
- IAG com maior taxa de completude funcional: **{melhor_taxa_full['IAG']}** ({melhor_taxa_full['Taxa_completude_%']:.1f}%)
- IAG com menor taxa de completude funcional: **{pior_taxa_full['IAG']}** ({pior_taxa_full['Taxa_completude_%']:.1f}%)
- Combinações IAG/Sistema excluídas (NAO_FUNCIONOU): {len(df_excl) if df_excl is not None else 0}
"""


# -----------------------------------------------------------------------------
# EXPORTACAO PARA EXCEL
# -----------------------------------------------------------------------------

def exportar_excel(df_long, df_iag_exec, df_iag_cat, df_geral, df_deltas, df_estab,
                   df_friedman, df_melhorou, df_piorou, df_excl,
                   df_rel, df_rel_exec, caminho_xlsx):
    with pd.ExcelWriter(caminho_xlsx, engine="openpyxl") as w:
        df_long.to_excel(w, sheet_name="dados_brutos_long", index=False)
        df_iag_exec.to_excel(w, sheet_name="resumo_IAG_Execucao", index=False)
        df_iag_cat.to_excel(w, sheet_name="resumo_IAG_Categoria", index=False)
        df_geral.to_excel(w, sheet_name="media_geral_por_IAG", index=False)
        df_rel.to_excel(w, sheet_name="reliability_IAG", index=False)
        df_rel_exec.to_excel(w, sheet_name="reliability_IAG_Execucao", index=False)
        df_deltas.to_excel(w, sheet_name="deltas_por_metrica", index=False)
        df_estab.to_excel(w, sheet_name="estabilidade_IAG", index=False)
        df_friedman.to_excel(w, sheet_name="teste_Friedman", index=False)
        df_melhorou.to_excel(w, sheet_name="top_melhorias", index=False)
        df_piorou.to_excel(w, sheet_name="top_pioras", index=False)
        if df_excl is not None and not df_excl.empty:
            df_excl.to_excel(w, sheet_name="exclusoes_NAO_FUNCIONOU", index=False)


# -----------------------------------------------------------------------------
# MAIN
# -----------------------------------------------------------------------------

def main():
    os.makedirs(PASTA_SAIDA, exist_ok=True)
    configurar_plot()

    print(">>> Lendo arquivos (3 execucoes x 8 sistemas x 7 IAGs) ...")
    df_long, df_excl = carregar_todos_dados(EXECUCOES, PASTAS, IAGS)
    print(f"    OK - {len(df_long):,} linhas carregadas")
    print(f"    IAGs:      {sorted(df_long['IAG'].unique())}")
    print(f"    Sistemas:  {sorted(df_long['Sistema'].unique())}")
    print(f"    Execucoes: {sorted(df_long['Execucao'].unique())}")
    if not df_excl.empty:
        print(f"    Exclusoes (NAO_FUNCIONOU): {len(df_excl)} combinacao(oes)")

    print("\n>>> Calculando resumos e estatisticas ...")
    df_iag_exec = resumo_por_iag_execucao(df_long)
    df_iag_cat  = resumo_por_iag_categoria(df_long)
    df_geral    = media_geral_por_iag(df_long)
    df_deltas   = deltas_entre_execucoes(df_long)
    df_estab    = estabilidade_por_iag(df_long)
    df_friedman = teste_friedman_por_iag(df_long)
    df_melhorou, df_piorou = metricas_que_mais_pioraram_e_melhoraram(df_deltas, top_n=15)
    df_rel      = reliability_por_iag(df_long, df_excl, EXECUCOES, PASTAS, IAGS)
    df_rel_exec = reliability_por_iag_execucao(df_long, df_excl, EXECUCOES, PASTAS, IAGS)

    print("\n--- Media geral por IAG (CONDICIONAL - exclui NAO_FUNCIONOU) ---")
    print(df_geral.to_string(index=False))
    print("\n--- Reliability por IAG (condicional vs efetiva) ---")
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
    grafico_reliability       (df_rel,   os.path.join(PASTA_SAIDA, "05b_reliability_cond_vs_efet.png"))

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

    print(">>> Gerando rascunho de texto academico (Markdown) ...")
    gerar_documento_rascunhos(df_long, df_excl, df_rel,
                              os.path.join(PASTA_SAIDA, "rascunho_secao_resultados.md"))

    print(">>> Exportando Excel consolidado ...")
    exportar_excel(df_long, df_iag_exec, df_iag_cat, df_geral, df_deltas, df_estab,
                   df_friedman, df_melhorou, df_piorou, df_excl,
                   df_rel, df_rel_exec,
                   os.path.join(PASTA_SAIDA, "analise_temporal_resultados.xlsx"))

    print(f"\n[OK] Concluido. Tudo foi salvo em: {os.path.abspath(PASTA_SAIDA)}")


if __name__ == "__main__":
    main()
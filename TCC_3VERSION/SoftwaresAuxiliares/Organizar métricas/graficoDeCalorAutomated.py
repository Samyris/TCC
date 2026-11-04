import os
import re
import json
import ast

# ─────────────────────────────────────────────
# Configurações
# ─────────────────────────────────────────────
BASE_PATH = r"C:\Users\Samyris\Documents\CEFET\TCCII\TCC_3VERSION"

PASTAS = [
    "ESTOQUE",
    "GERENCIADORPROJETOS",
    "RESTAURANTE",
    "RPG",
    "BANCO",
    "BIBLIOTECA",
    "ESTACIONAMENTO",
    "FINANCAS",
]

IAGS = [
    "AWSCodeWhisperer",
    "ChatGpt",
    "Gemini",
    "GeminiPlus",
    "ClaudeSonnet",
    "DeepSeek",
    "GitHubCopilot",
]

LABELS_IAGS = {
    "AWSCodeWhisperer": "AWS",
    "ChatGpt":          "GPT",
    "Gemini":           "Gemini",
    "GeminiPlus":       "GeminiPlus",
    "ClaudeSonnet":     "Claude",
    "DeepSeek":         "DeepSeek",
    "GitHubCopilot":    "Copilot",
}

GRUPOS = [
    "coesao",
    "acoplamento",
    "tamanho1",
    "tamanho2",
    "tamanho3",
    "tamanho4",
    "ocultacao",
    "heranca",
]

GRUPOS_NOMES = {
    "coesao":      "Samyris_Coesão",
    "acoplamento": "Samyris_Acoplamento",
    "tamanho1":    "Samyris_Tamanho 1",
    "tamanho2":    "Samyris_Tamanho 2",
    "tamanho3":    "Samyris_Tamanho 3",
    "tamanho4":    "Samyris_Tamanho 4",
    "ocultacao":   "Samyris_Ocultação de Informações",
    "heranca":     "Samyris_Herança",
}

# ─────────────────────────────────────────────
# Parser de listas aninhadas
# ─────────────────────────────────────────────
def extrair_lista(texto, pos_inicio):
    """Extrai uma lista (possivelmente aninhada) a partir do índice do '[' de abertura."""
    profundidade = 0
    for i in range(pos_inicio, len(texto)):
        if texto[i] == '[':
            profundidade += 1
        elif texto[i] == ']':
            profundidade -= 1
            if profundidade == 0:
                return texto[pos_inicio:i + 1]
    return None

# ─────────────────────────────────────────────
# Leitura do resultados_formatados.txt
# ─────────────────────────────────────────────
def ler_resultado(caminho):
    with open(caminho, "r", encoding="utf-8") as f:
        texto = f.read()

    resultado = {}
    for grupo in GRUPOS:
        m_metricas = re.search(rf'metricas_{grupo}\s*=\s*(\[)', texto)
        m_dados    = re.search(rf'dados_{grupo}\s*=\s*(\[)',    texto)

        if m_metricas and m_dados:
            str_metricas = extrair_lista(texto, m_metricas.start(1))
            str_dados    = extrair_lista(texto, m_dados.start(1))

            if str_metricas and str_dados:
                resultado[grupo] = {
                    "metricas": ast.literal_eval(str_metricas),
                    "dados":    ast.literal_eval(str_dados),
                }
            else:
                resultado[grupo] = None
        else:
            resultado[grupo] = None

    return resultado

# ─────────────────────────────────────────────
# Montagem do np.array por grupo
# ─────────────────────────────────────────────
def montar_dados_grupo(resultados_por_iag, grupo, iags_presentes):
    metricas    = None
    dados_iags  = []
    iags_usadas = []

    for iag in iags_presentes:
        dados_iag = resultados_por_iag[iag]
        if dados_iag is None or dados_iag.get(grupo) is None:
            continue

        info = dados_iag[grupo]

        if metricas is None:
            metricas = info["metricas"]

        linha = []
        for i in range(len(metricas)):
            if i < len(info["dados"]):
                linha.append(info["dados"][i])
            else:
                linha.append([0, 0, 0])

        dados_iags.append(linha)
        iags_usadas.append(iag)

    return metricas, dados_iags, iags_usadas

# ─────────────────────────────────────────────
# Templates do arquivo Python gerado
# ─────────────────────────────────────────────
TEMPLATE_CABECALHO = '''\
import matplotlib.pyplot as plt
import numpy as np
import seaborn as sns
import os

# ================================================
# GRÁFICOS DE CALOR — {sistema}
# ================================================

modelos = {modelos}
categorias = ['Bom', 'Regular', 'Ruim']

def criar_heatmap(grupo_nome, metricas, dados_metricas, pasta_saida=None):
    fig, axes = plt.subplots(1, 3, figsize=(18, 6), sharey=True)
    fig.suptitle(f\'Métricas de {{grupo_nome}} — {sistema}\', fontsize=14, fontweight=\'bold\')

    for i, categoria in enumerate(categorias):
        dados_categoria = dados_metricas[:, :, i].T

        sns.heatmap(
            dados_categoria,
            annot=True,
            fmt=".1f",
            cmap="YlGn" if i == 0 else "YlOrBr" if i == 1 else "OrRd",
            vmin=0,
            vmax=100,
            ax=axes[i],
            cbar_kws={{"label": "Porcentagem (%)"}},
            linewidths=0.5,
            linecolor="white"
        )

        axes[i].set_title(f\'Avaliação: {{categoria}}\')
        axes[i].set_xlabel("Modelos")
        axes[i].set_xticklabels(modelos, rotation=45)
        if i == 0:
            axes[i].set_ylabel("Métricas")
        else:
            axes[i].set_ylabel("")
        axes[i].set_yticklabels(metricas, rotation=0)

    plt.subplots_adjust(top=0.88, wspace=0.3)

    if pasta_saida:
        os.makedirs(pasta_saida, exist_ok=True)
        nome_arquivo = grupo_nome.replace(" ", "_").replace("/", "-")
        caminho = os.path.join(pasta_saida, f\'{{nome_arquivo}}.png\')
        plt.savefig(caminho, bbox_inches="tight", dpi=150, pad_inches=0.3)
        print(f\'  Salvo: {{caminho}}\')

    plt.show()

'''

TEMPLATE_RODAPE = '''\
# ================================================
# GERAR OS GRÁFICOS
# ================================================
grupos_lista = [
{entradas}
]

PASTA_SAIDA = r"{pasta_graficos}"

for nome, metricas, dados in grupos_lista:
    criar_heatmap(nome, metricas, dados, PASTA_SAIDA)
'''

# ─────────────────────────────────────────────
# Gerador do arquivo Python por sistema
# ─────────────────────────────────────────────
def gerar_arquivo_python(pasta, resultados_por_iag, iags_presentes, caminho_saida):
    linhas = []

    labels = [LABELS_IAGS.get(iag, iag) for iag in iags_presentes]
    cabecalho = TEMPLATE_CABECALHO.format(
        sistema=pasta,
        modelos=repr(labels),
    )
    linhas.append(cabecalho)

    linhas.append("# ================================================")
    linhas.append(f"# DADOS — {pasta}")
    linhas.append("# ================================================\n")

    entradas_grupos = []

    for grupo in GRUPOS:
        metricas, dados_iags, iags_usadas = montar_dados_grupo(
            resultados_por_iag, grupo, iags_presentes
        )

        if not metricas or not dados_iags:
            print(f"  [AVISO] Grupo '{grupo}' sem dados para {pasta}, pulando.")
            continue

        nome_var_metricas = f"metricas_{grupo}"
        nome_var_dados    = f"dados_{grupo}"
        nome_display      = GRUPOS_NOMES[grupo]

        linhas.append(f"# {nome_display}")
        linhas.append(f"{nome_var_metricas} = {json.dumps(metricas)}")
        linhas.append(f"{nome_var_dados} = np.array(")
        linhas.append(f"    {json.dumps(dados_iags, separators=(',', ':'))}")
        linhas.append(f", dtype=float)\n")

        entradas_grupos.append(
            f"    ({repr(nome_display)}, {nome_var_metricas}, {nome_var_dados}),"
        )

    pasta_graficos = os.path.join(BASE_PATH, pasta, "Graficos")
    rodape = TEMPLATE_RODAPE.format(
        entradas="\n".join(entradas_grupos),
        pasta_graficos=pasta_graficos,
    )
    linhas.append(rodape)

    with open(caminho_saida, "w", encoding="utf-8") as f:
        f.write("\n".join(linhas))

    print(f"  → Arquivo gerado: {caminho_saida}")

# ─────────────────────────────────────────────
# Loop principal
# ─────────────────────────────────────────────
total_ok    = 0
total_erros = []

for pasta in PASTAS:
    print(f"\n{'='*60}")
    print(f"Sistema: {pasta}")
    print('='*60)

    resultados_por_iag = {}
    iags_presentes     = []

    for iag in IAGS:
        caminho_txt = os.path.join(BASE_PATH, pasta, "ResultadosCK", iag, "resultados_formatados.txt")

        if not os.path.exists(caminho_txt):
            print(f"  [PULADO] {iag}: arquivo não encontrado")
            continue

        try:
            resultados_por_iag[iag] = ler_resultado(caminho_txt)
            iags_presentes.append(iag)
            print(f"  [OK]     {iag}")
        except Exception as e:
            print(f"  [ERRO]   {iag}: {e}")
            total_erros.append((pasta, iag, str(e)))

    if not iags_presentes:
        print(f"  Nenhuma IAG com dados para {pasta}, pulando geração.")
        continue

    caminho_saida = os.path.join(BASE_PATH, pasta, f"graficos_{pasta.lower()}.py")

    try:
        gerar_arquivo_python(pasta, resultados_por_iag, iags_presentes, caminho_saida)
        total_ok += 1
    except Exception as e:
        print(f"  [ERRO ao gerar arquivo Python] {e}")
        total_erros.append((pasta, "geração", str(e)))

# ─────────────────────────────────────────────
# Resumo
# ─────────────────────────────────────────────
print(f"\n{'='*60}")
print(f"Concluído: {total_ok} arquivo(s) gerado(s)  |  {len(total_erros)} erro(s)")
if total_erros:
    print("\nErros:")
    for pasta, iag, msg in total_erros:
        print(f"  - {pasta}/{iag}: {msg}")
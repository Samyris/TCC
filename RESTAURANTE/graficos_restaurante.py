import matplotlib.pyplot as plt
import numpy as np
import seaborn as sns
import os

# ================================================
# GRÁFICOS DE CALOR — RESTAURANTE
# ================================================

modelos = ['AWS', 'GPT', 'Gemini', 'GeminiPlus', 'Claude', 'DeepSeek', 'Copilot']
categorias = ['Bom', 'Regular', 'Ruim']

def criar_heatmap(grupo_nome, metricas, dados_metricas, pasta_saida=None):
    fig, axes = plt.subplots(1, 3, figsize=(18, 6), sharey=True)
    fig.suptitle(f'Métricas de {grupo_nome} — RESTAURANTE', fontsize=14, fontweight='bold')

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
            cbar_kws={"label": "Porcentagem (%)"},
            linewidths=0.5,
            linecolor="white"
        )

        axes[i].set_title(f'Avaliação: {categoria}')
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
        caminho = os.path.join(pasta_saida, f'{nome_arquivo}.png')
        plt.savefig(caminho, bbox_inches="tight", dpi=150, pad_inches=0.3)
        print(f'  Salvo: {caminho}')

    plt.show()


# ================================================
# DADOS — RESTAURANTE
# ================================================

# Coesão
metricas_coesao = ["lcom", "tcc", "lcc"]
dados_coesao = np.array(
    [[[62.5,0,37.5],[0,0,100],[0,0,100]],[[85.7,0,14.3],[0,0,100],[0,0,100]],[[80,0,20],[0,0,100],[0,0,100]],[[80,0,20],[0,0,100],[0,0,100]],[[61.5,0,38.5],[0,0,100],[0,0,100]],[[72.7,0,27.3],[0,0,100],[0,0,100]],[[81.8,0,18.2],[0,0,100],[0,0,100]]]
, dtype=float)

# Acoplamento
metricas_acoplamento = ["cbo", "fanin", "fanout", "rfc", "nosi"]
dados_acoplamento = np.array(
    [[[100,0,0],[50,50,0],[100,0,0],[37.5,50,12.5],[62.5,25,12.5]],[[100,0,0],[71.4,28.6,0],[100,0,0],[71.4,28.6,0],[100,0,0]],[[100,0,0],[80,20,0],[100,0,0],[80,20,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[80,20,0],[100,0,0]],[[92.3,7.7,0],[100,0,0],[76.9,23.1,0],[61.5,15.4,23.1],[53.8,38.5,7.7]],[[100,0,0],[54.5,45.5,0],[90.9,9.1,0],[36.4,45.5,18.2],[81.8,9.1,9.1]],[[100,0,0],[72.7,27.3,0],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Tamanho 1
metricas_tamanho1 = ["wmc", "loc", "totalMethodsQty", "staticMethodsQty", "publicMethodsQty", "abstractMethodsQty", "finalMethodsQty", "synchronizedMethodsQty"]
dados_tamanho1 = np.array(
    [[[50,37.5,12.5],[50,37.5,12.5],[37.5,62.5,0],[87.5,0,12.5],[37.5,62.5,0],[100,0,0],[100,0,0],[100,0,0]],[[71.4,28.6,0],[71.4,28.6,0],[71.4,28.6,0],[100,0,0],[57.1,42.9,0],[100,0,0],[100,0,0],[100,0,0]],[[60,40,0],[60,40,0],[60,40,0],[100,0,0],[40,60,0],[100,0,0],[100,0,0],[100,0,0]],[[80,20,0],[80,20,0],[60,40,0],[100,0,0],[60,40,0],[100,0,0],[100,0,0],[100,0,0]],[[38.5,53.8,7.7],[46.2,38.5,15.4],[38.5,38.5,23.1],[92.3,7.7,0],[46.2,30.8,23.1],[100,0,0],[100,0,0],[100,0,0]],[[18.2,54.5,27.3],[36.4,54.5,9.1],[27.3,45.5,27.3],[100,0,0],[27.3,45.5,27.3],[100,0,0],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[100,0,0],[81.8,18.2,0],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Tamanho 2
metricas_tamanho2 = ["totalFieldsQty", "publicFieldsQty", "finalFieldsQty", "staticFieldsQty", "synchronizedFieldsQty", "anonymousClassesQty", "innerClassesQty"]
dados_tamanho2 = np.array(
    [[[62.5,25,12.5],[100,0,0],[100,0,0],[87.5,12.5,0],[100,0,0],[100,0,0],[100,0,0]],[[57.1,42.9,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[80,20,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[60,40,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[46.2,30.8,23.1],[100,0,0],[53.8,23.1,23.1],[92.3,7.7,0],[100,0,0],[100,0,0],[92.3,0,7.7]],[[45.5,36.4,18.2],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[45.5,45.5,9.1],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Tamanho 3
metricas_tamanho3 = ["numbersQty", "assignmentsQty", "stringLiteralsQty", "variablesQty", "lambdasQty", "uniqueWordsQty", "logStatementsQty", "modifiers"]
dados_tamanho3 = np.array(
    [[[87.5,0,12.5],[50,37.5,12.5],[62.5,0,37.5],[62.5,25,12.5],[100,0,0],[87.5,12.5,0],[100,0,0],[100,0,0]],[[71.4,28.6,0],[71.4,28.6,0],[57.1,42.9,0],[85.7,14.3,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[60,40,0],[100,0,0],[40,60,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[80,20,0],[80,20,0],[60,40,0],[80,20,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[61.5,15.4,23.1],[46.2,46.2,7.7],[30.8,38.5,30.8],[46.2,46.2,7.7],[84.6,7.7,7.7],[69.2,23.1,7.7],[100,0,0],[30.8,69.2,0]],[[45.5,36.4,18.2],[27.3,63.6,9.1],[36.4,18.2,45.5],[45.5,45.5,9.1],[90.9,9.1,0],[63.6,27.3,9.1],[100,0,0],[90.9,9.1,0]],[[81.8,18.2,0],[72.7,27.3,0],[27.3,72.7,0],[81.8,18.2,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Tamanho 4
metricas_tamanho4 = ["returnQty", "loopQty", "comparisonsQty", "tryCatchQty", "parenthesizedExpsQty", "mathOperationsQty", "maxNestedBlocksQty"]
dados_tamanho4 = np.array(
    [[[25,62.5,12.5],[87.5,12.5,0],[87.5,12.5,0],[100,0,0],[100,0,0],[87.5,12.5,0],[87.5,12.5,0]],[[71.4,28.6,0],[100,0,0],[85.7,14.3,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[40,60,0],[80,20,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[80,20,0]],[[80,20,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[38.5,38.5,23.1],[92.3,0,7.7],[84.6,15.4,0],[100,0,0],[100,0,0],[84.6,0,15.4],[76.9,23.1,0]],[[27.3,63.6,9.1],[90.9,9.1,0],[100,0,0],[100,0,0],[100,0,0],[90.9,9.1,0],[72.7,27.3,0]],[[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Ocultação de Informações
metricas_ocultacao = ["privateMethodsQty", "protectedMethodsQty", "defaultMethodsQty", "privateFieldsQty", "protectedFieldsQty", "defaultFieldsQty"]
dados_ocultacao = np.array(
    [[[100,0,0],[100,0,0],[87.5,0,12.5],[50,37.5,12.5],[100,0,0],[87.5,12.5,0]],[[100,0,0],[100,0,0],[100,0,0],[42.9,42.9,14.3],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[40,60,0],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[40,60,0],[100,0,0],[100,0,0]],[[92.3,0,7.7],[100,0,0],[92.3,7.7,0],[46.2,30.8,23.1],[100,0,0],[100,0,0]],[[90.9,0,9.1],[100,0,0],[100,0,0],[18.2,54.5,27.3],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[36.4,45.5,18.2],[100,0,0],[100,0,0]]]
, dtype=float)

# Herança
metricas_heranca = ["dit", "noc"]
dados_heranca = np.array(
    [[[100,0,0],[100,0,0]],[[100,0,0],[100,0,0]],[[100,0,0],[100,0,0]],[[100,0,0],[100,0,0]],[[100,0,0],[100,0,0]],[[100,0,0],[100,0,0]],[[100,0,0],[100,0,0]]]
, dtype=float)

# ================================================
# GERAR OS GRÁFICOS
# ================================================
grupos_lista = [
    ('Samyris_Coesão', metricas_coesao, dados_coesao),
    ('Samyris_Acoplamento', metricas_acoplamento, dados_acoplamento),
    ('Samyris_Tamanho 1', metricas_tamanho1, dados_tamanho1),
    ('Samyris_Tamanho 2', metricas_tamanho2, dados_tamanho2),
    ('Samyris_Tamanho 3', metricas_tamanho3, dados_tamanho3),
    ('Samyris_Tamanho 4', metricas_tamanho4, dados_tamanho4),
    ('Samyris_Ocultação de Informações', metricas_ocultacao, dados_ocultacao),
    ('Samyris_Herança', metricas_heranca, dados_heranca),
]

PASTA_SAIDA = r"C:\Users\Samyris\Documents\CEFET\TCCII\EstudoPiloto\RESTAURANTE\Graficos"

for nome, metricas, dados in grupos_lista:
    criar_heatmap(nome, metricas, dados, PASTA_SAIDA)

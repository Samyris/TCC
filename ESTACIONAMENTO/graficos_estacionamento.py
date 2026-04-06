import matplotlib.pyplot as plt
import numpy as np
import seaborn as sns
import os

# ================================================
# GRÁFICOS DE CALOR — ESTACIONAMENTO
# ================================================

modelos = ['AWS', 'GPT', 'Gemini', 'GeminiPlus', 'Claude', 'DeepSeek', 'Copilot']
categorias = ['Bom', 'Regular', 'Ruim']

def criar_heatmap(grupo_nome, metricas, dados_metricas, pasta_saida=None):
    fig, axes = plt.subplots(1, 3, figsize=(18, 6), sharey=True)
    fig.suptitle(f'Métricas de {grupo_nome} — ESTACIONAMENTO', fontsize=14, fontweight='bold')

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
# DADOS — ESTACIONAMENTO
# ================================================

# Samyris_Coesão
metricas_coesao = ["lcom", "tcc", "lcc"]
dados_coesao = np.array(
    [[[100,0,0],[0,0,100],[0,0,100]],[[100,0,0],[0,0,100],[0,0,100]],[[100,0,0],[0,0,100],[0,0,100]],[[100,0,0],[0,0,100],[0,0,100]],[[100,0,0],[0,0,100],[0,0,100]],[[33.3,0,66.7],[0,0,100],[0,0,100]],[[100,0,0],[0,0,100],[0,0,100]]]
, dtype=float)

# Samyris_Acoplamento
metricas_acoplamento = ["cbo", "fanin", "fanout", "rfc", "nosi"]
dados_acoplamento = np.array(
    [[[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[66.7,33.3,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[66.7,33.3,0],[100,0,0]],[[100,0,0],[75,25,0],[100,0,0],[50,25,25],[75,0,25]],[[100,0,0],[66.7,33.3,0],[100,0,0],[0,100,0],[0,66.7,33.3]],[[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Samyris_Tamanho 1
metricas_tamanho1 = ["wmc", "loc", "totalMethodsQty", "staticMethodsQty", "publicMethodsQty", "abstractMethodsQty", "finalMethodsQty", "synchronizedMethodsQty"]
dados_tamanho1 = np.array(
    [[[66.7,33.3,0],[33.3,66.7,0],[100,0,0],[100,0,0],[33.3,66.7,0],[100,0,0],[100,0,0],[100,0,0]],[[66.7,33.3,0],[33.3,66.7,0],[100,0,0],[100,0,0],[33.3,66.7,0],[100,0,0],[100,0,0],[100,0,0]],[[66.7,33.3,0],[33.3,66.7,0],[66.7,33.3,0],[100,0,0],[33.3,66.7,0],[100,0,0],[100,0,0],[100,0,0]],[[33.3,66.7,0],[33.3,66.7,0],[66.7,33.3,0],[100,0,0],[66.7,33.3,0],[100,0,0],[100,0,0],[100,0,0]],[[25,25,50],[25,50,25],[0,75,25],[75,0,25],[25,50,25],[100,0,0],[100,0,0],[100,0,0]],[[0,33.3,66.7],[0,33.3,66.7],[0,100,0],[66.7,0,33.3],[33.3,33.3,33.3],[100,0,0],[100,0,0],[100,0,0]],[[66.7,33.3,0],[33.3,66.7,0],[100,0,0],[100,0,0],[66.7,33.3,0],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Samyris_Tamanho 2
metricas_tamanho2 = ["totalFieldsQty", "publicFieldsQty", "finalFieldsQty", "staticFieldsQty", "synchronizedFieldsQty", "anonymousClassesQty", "innerClassesQty"]
dados_tamanho2 = np.array(
    [[[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[0,75,25],[100,0,0],[75,0,25],[75,0,25],[100,0,0],[100,0,0],[100,0,0]],[[33.3,66.7,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Samyris_Tamanho 3
metricas_tamanho3 = ["numbersQty", "assignmentsQty", "stringLiteralsQty", "variablesQty", "lambdasQty", "uniqueWordsQty", "logStatementsQty", "modifiers"]
dados_tamanho3 = np.array(
    [[[33.3,66.7,0],[66.7,33.3,0],[33.3,33.3,33.3],[66.7,33.3,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[66.7,33.3,0],[66.7,33.3,0],[33.3,66.7,0],[66.7,33.3,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[66.7,33.3,0],[66.7,33.3,0],[33.3,66.7,0],[66.7,33.3,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[33.3,66.7,0],[66.7,33.3,0],[33.3,33.3,33.3],[66.7,33.3,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[50,25,25],[25,50,25],[50,25,25],[50,25,25],[100,0,0],[50,25,25],[100,0,0],[100,0,0]],[[0,66.7,33.3],[0,100,0],[33.3,0,66.7],[0,100,0],[100,0,0],[33.3,66.7,0],[100,0,0],[100,0,0]],[[66.7,33.3,0],[66.7,33.3,0],[33.3,66.7,0],[66.7,33.3,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Samyris_Tamanho 4
metricas_tamanho4 = ["returnQty", "loopQty", "comparisonsQty", "tryCatchQty", "parenthesizedExpsQty", "mathOperationsQty", "maxNestedBlocksQty"]
dados_tamanho4 = np.array(
    [[[33.3,66.7,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[66.7,33.3,0],[66.7,33.3,0]],[[33.3,66.7,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[33.3,66.7,0]],[[33.3,66.7,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[66.7,33.3,0],[66.7,33.3,0]],[[66.7,33.3,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[66.7,33.3,0],[66.7,33.3,0]],[[0,25,75],[50,25,25],[75,25,0],[100,0,0],[100,0,0],[50,25,25],[50,25,25]],[[0,66.7,33.3],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[66.7,0,33.3],[33.3,66.7,0]],[[66.7,33.3,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[66.7,33.3,0],[33.3,66.7,0]]]
, dtype=float)

# Samyris_Ocultação de Informações
metricas_ocultacao = ["privateMethodsQty", "protectedMethodsQty", "defaultMethodsQty", "privateFieldsQty", "protectedFieldsQty", "defaultFieldsQty"]
dados_ocultacao = np.array(
    [[[100,0,0],[100,0,0],[100,0,0],[33.3,66.7,0],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[33.3,66.7,0],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[33.3,66.7,0],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[33.3,66.7,0],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[75,0,25],[0,100,0],[100,0,0],[75,0,25]],[[66.7,0,33.3],[100,0,0],[100,0,0],[0,66.7,33.3],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[66.7,33.3,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Samyris_Herança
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

PASTA_SAIDA = r"C:\Users\Samyris\Documents\CEFET\TCCII\TCC\ESTACIONAMENTO\Graficos"

for nome, metricas, dados in grupos_lista:
    criar_heatmap(nome, metricas, dados, PASTA_SAIDA)

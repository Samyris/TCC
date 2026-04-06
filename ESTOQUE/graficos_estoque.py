import matplotlib.pyplot as plt
import numpy as np
import seaborn as sns
import os

# ================================================
# GRÁFICOS DE CALOR — ESTOQUE
# ================================================

modelos = ['AWS', 'GPT', 'Gemini', 'GeminiPlus', 'Claude', 'DeepSeek', 'Copilot']
categorias = ['Bom', 'Regular', 'Ruim']

def criar_heatmap(grupo_nome, metricas, dados_metricas, pasta_saida=None):
    fig, axes = plt.subplots(1, 3, figsize=(18, 6), sharey=True)
    fig.suptitle(f'Métricas de {grupo_nome} — ESTOQUE', fontsize=14, fontweight='bold')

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
# DADOS — ESTOQUE
# ================================================

# Samyris_Coesão
metricas_coesao = ["lcom", "tcc", "lcc"]
dados_coesao = np.array(
    [[[71.4,0,28.6],[0,0,100],[0,0,100]],[[50,0,50],[0,0,100],[0,0,100]],[[100,0,0],[0,0,100],[0,0,100]],[[33.3,0,66.7],[0,0,100],[0,0,100]],[[71.4,0,28.6],[0,0,100],[0,0,100]],[[66.7,0,33.3],[0,0,100],[0,0,100]],[[83.3,0,16.7],[0,0,100],[0,0,100]]]
, dtype=float)

# Samyris_Acoplamento
metricas_acoplamento = ["cbo", "fanin", "fanout", "rfc", "nosi"]
dados_acoplamento = np.array(
    [[[100,0,0],[71.4,28.6,0],[100,0,0],[71.4,0,28.6],[85.7,0,14.3]],[[100,0,0],[83.3,16.7,0],[100,0,0],[83.3,16.7,0],[83.3,16.7,0]],[[100,0,0],[100,0,0],[100,0,0],[66.7,0,33.3],[66.7,33.3,0]],[[100,0,0],[100,0,0],[100,0,0],[66.7,0,33.3],[66.7,0,33.3]],[[100,0,0],[57.1,42.9,0],[100,0,0],[28.6,42.9,28.6],[35.7,35.7,28.6]],[[100,0,0],[83.3,16.7,0],[100,0,0],[50,16.7,33.3],[66.7,16.7,16.7]],[[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Samyris_Tamanho 1
metricas_tamanho1 = ["wmc", "loc", "totalMethodsQty", "staticMethodsQty", "publicMethodsQty", "abstractMethodsQty", "finalMethodsQty", "synchronizedMethodsQty"]
dados_tamanho1 = np.array(
    [[[57.1,14.3,28.6],[57.1,28.6,14.3],[28.6,57.1,14.3],[85.7,0,14.3],[42.9,42.9,14.3],[100,0,0],[100,0,0],[100,0,0]],[[66.7,33.3,0],[83.3,16.7,0],[66.7,33.3,0],[100,0,0],[33.3,50,16.7],[100,0,0],[100,0,0],[100,0,0]],[[33.3,33.3,33.3],[66.7,0,33.3],[0,100,0],[66.7,0,33.3],[33.3,66.7,0],[100,0,0],[100,0,0],[100,0,0]],[[0,66.7,33.3],[33.3,33.3,33.3],[0,66.7,33.3],[66.7,0,33.3],[33.3,33.3,33.3],[100,0,0],[100,0,0],[100,0,0]],[[7.1,57.1,35.7],[35.7,35.7,28.6],[21.4,57.1,21.4],[85.7,0,14.3],[35.7,35.7,28.6],[100,0,0],[100,0,0],[100,0,0]],[[16.7,33.3,50],[16.7,50,33.3],[16.7,16.7,66.7],[83.3,0,16.7],[33.3,16.7,50],[100,0,0],[100,0,0],[100,0,0]],[[83.3,16.7,0],[83.3,16.7,0],[66.7,33.3,0],[100,0,0],[33.3,50,16.7],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Samyris_Tamanho 2
metricas_tamanho2 = ["totalFieldsQty", "publicFieldsQty", "finalFieldsQty", "staticFieldsQty", "synchronizedFieldsQty", "anonymousClassesQty", "innerClassesQty"]
dados_tamanho2 = np.array(
    [[[28.6,57.1,14.3],[100,0,0],[85.7,14.3,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[66.7,33.3,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[33.3,66.7,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[0,66.7,33.3],[100,0,0],[100,0,0],[66.7,33.3,0],[100,0,0],[100,0,0],[100,0,0]],[[64.3,21.4,14.3],[92.9,0,7.1],[85.7,7.1,7.1],[92.9,0,7.1],[100,0,0],[100,0,0],[100,0,0]],[[16.7,33.3,50],[100,0,0],[100,0,0],[83.3,16.7,0],[100,0,0],[100,0,0],[100,0,0]],[[50,50,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Samyris_Tamanho 3
metricas_tamanho3 = ["numbersQty", "assignmentsQty", "stringLiteralsQty", "variablesQty", "lambdasQty", "uniqueWordsQty", "logStatementsQty", "modifiers"]
dados_tamanho3 = np.array(
    [[[71.4,14.3,14.3],[28.6,57.1,14.3],[71.4,14.3,14.3],[57.1,14.3,28.6],[85.7,14.3,0],[71.4,28.6,0],[100,0,0],[100,0,0]],[[66.7,33.3,0],[50,50,0],[83.3,16.7,0],[83.3,16.7,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[66.7,0,33.3],[33.3,33.3,33.3],[66.7,0,33.3],[66.7,0,33.3],[100,0,0],[66.7,33.3,0],[100,0,0],[100,0,0]],[[33.3,33.3,33.3],[0,66.7,33.3],[66.7,0,33.3],[66.7,0,33.3],[100,0,0],[66.7,0,33.3],[100,0,0],[100,0,0]],[[35.7,35.7,28.6],[28.6,50,21.4],[50,0,50],[21.4,57.1,21.4],[92.9,7.1,0],[57.1,42.9,0],[100,0,0],[100,0,0]],[[50,33.3,16.7],[16.7,50,33.3],[33.3,33.3,33.3],[16.7,50,33.3],[100,0,0],[33.3,66.7,0],[100,0,0],[100,0,0]],[[83.3,16.7,0],[66.7,33.3,0],[33.3,66.7,0],[83.3,16.7,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Samyris_Tamanho 4
metricas_tamanho4 = ["returnQty", "loopQty", "comparisonsQty", "tryCatchQty", "parenthesizedExpsQty", "mathOperationsQty", "maxNestedBlocksQty"]
dados_tamanho4 = np.array(
    [[[28.6,57.1,14.3],[85.7,14.3,0],[85.7,0,14.3],[85.7,14.3,0],[100,0,0],[85.7,14.3,0],[85.7,14.3,0]],[[33.3,66.7,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]],[[0,100,0],[66.7,33.3,0],[66.7,33.3,0],[100,0,0],[100,0,0],[66.7,33.3,0],[66.7,33.3,0]],[[0,66.7,33.3],[66.7,33.3,0],[66.7,33.3,0],[66.7,33.3,0],[100,0,0],[66.7,0,33.3],[66.7,33.3,0]],[[21.4,50,28.6],[78.6,21.4,0],[85.7,14.3,0],[71.4,28.6,0],[100,0,0],[50,42.9,7.1],[57.1,35.7,7.1]],[[16.7,16.7,66.7],[83.3,16.7,0],[66.7,16.7,16.7],[100,0,0],[100,0,0],[83.3,16.7,0],[66.7,33.3,0]],[[33.3,66.7,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]]]
, dtype=float)

# Samyris_Ocultação de Informações
metricas_ocultacao = ["privateMethodsQty", "protectedMethodsQty", "defaultMethodsQty", "privateFieldsQty", "protectedFieldsQty", "defaultFieldsQty"]
dados_ocultacao = np.array(
    [[[85.7,0,14.3],[100,0,0],[100,0,0],[14.3,57.1,28.6],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[66.7,33.3,0],[100,0,0],[100,0,0]],[[66.7,0,33.3],[100,0,0],[100,0,0],[0,100,0],[100,0,0],[100,0,0]],[[66.7,0,33.3],[100,0,0],[100,0,0],[0,66.7,33.3],[100,0,0],[100,0,0]],[[71.4,21.4,7.1],[100,0,0],[100,0,0],[50,42.9,7.1],[100,0,0],[100,0,0]],[[83.3,0,16.7],[100,0,0],[100,0,0],[16.7,33.3,50],[100,0,0],[100,0,0]],[[100,0,0],[100,0,0],[100,0,0],[16.7,50,33.3],[100,0,0],[100,0,0]]]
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

PASTA_SAIDA = r"C:\Users\Samyris\Documents\CEFET\TCCII\TCC\ESTOQUE\Graficos"

for nome, metricas, dados in grupos_lista:
    criar_heatmap(nome, metricas, dados, PASTA_SAIDA)

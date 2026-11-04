import matplotlib.pyplot as plt
import numpy as np
import seaborn as sns

# Configurações globais
# Modelos baseados nos arquivos enviados 
modelos = ['AWS CodeWhisperer', 'ChatGPT', 'Claude Sonnet', 'DeepSeek', 'Gemini', 'Gemini Plus', 'GitHub Copilot']
categorias_aval = ['Bom', 'Regular', 'Ruim']

def criar_heatmap(grupo_nome, metricas, dados_metricas):
    """
    Cria uma figura com 3 subplots (Bom, Regular, Ruim) para um grupo de métricas.
    """
    fig, axes = plt.subplots(1, 3, figsize=(20, 8), sharey=True)
    fig.suptitle(f'Métricas de {grupo_nome}', y=1.02, fontsize=16, fontweight='bold')
    
    for i, categoria in enumerate(categorias_aval):
        # Transpõe os dados para que o eixo Y sejam as métricas e o X os modelos
        # dados_metricas tem formato (num_modelos, num_metricas, 3)
        dados_categoria = dados_metricas[:, :, i].T 
        
        sns.heatmap(
            dados_categoria,
            annot=True,
            fmt=".1f",
            cmap="YlGn" if i == 0 else "YlOrBr" if i == 1 else "OrRd",
            vmin=0,
            vmax=100,
            ax=axes[i],
            cbar_kws={'label': 'Porcentagem (%)'},
            linewidths=0.5,
            linecolor='white'
        )
        
        axes[i].set_title(f'Avaliação: {categoria}', fontsize=12)
        axes[i].set_xlabel('Modelos')
        axes[i].set_xticklabels(modelos, rotation=45, ha='right')
        
        if i == 0:
            axes[i].set_ylabel('Métricas')
            axes[i].set_yticklabels(metricas, rotation=0)
        else:
            axes[i].set_ylabel('')

    plt.tight_layout()
    plt.show()

# ================================================
# DADOS EXTRAÍDOS DOS ARQUIVOS 
# Cada entrada segue o padrão: [Bom, Regular, Ruim]
# ================================================

# 1. Coesão 
metricas_coesao = ["lcom", "tcc", "lcc"]
dados_coesao = np.array([
    [[20, 0, 80], [0, 0, 100], [0, 0, 100]],          # AWS CodeWhisperer [cite: 1]
    [[100, 0, 0], [0, 0, 100], [0, 0, 100]],          # ChatGPT [cite: 2]
    [[16.7, 0, 83.3], [0, 0, 100], [0, 0, 100]],      # Claude Sonnet [cite: 3]
    [[0, 0, 100], [0, 0, 100], [0, 0, 100]],          # DeepSeek [cite: 4]
    [[66.7, 0, 33.3], [0, 0, 100], [0, 0, 100]],      # Gemini [cite: 5]
    [[66.7, 0, 33.3], [0, 0, 100], [0, 0, 100]],      # Gemini Plus [cite: 6]
    [[100, 0, 0], [0, 0, 100], [0, 0, 100]]           # GitHub Copilot [cite: 7]
])

# 2. Acoplamento 
metricas_acoplamento = ["cbo", "fanin", "fanout", "rfc"]
dados_acoplamento = np.array([
    [[100, 0, 0], [80, 20, 0], [100, 0, 0], [60, 0, 40]],       # [cite: 1]
    [[100, 0, 0], [66.7, 33.3, 0], [100, 0, 0], [66.7, 33.3, 0]], # [cite: 2]
    [[100, 0, 0], [33.3, 66.7, 0], [100, 0, 0], [66.7, 0, 33.3]], # [cite: 3]
    [[100, 0, 0], [100, 0, 0], [100, 0, 0], [50, 0, 50]],       # [cite: 4]
    [[100, 0, 0], [100, 0, 0], [100, 0, 0], [33.3, 66.7, 0]],   # [cite: 5]
    [[100, 0, 0], [100, 0, 0], [100, 0, 0], [33.3, 66.7, 0]],   # [cite: 6]
    [[100, 0, 0], [80, 20, 0], [100, 0, 0], [80, 20, 0]]        # [cite: 7]
])

# 3. Tamanho 1 (Exemplo de uma das 4 partes de tamanho) 
metricas_tamanho1 = ["wmc", "loc", "totalMethodsQty", "staticMethodsQty", "publicMethodsQty", "abstractMethodsQty", "finalMethodsQty", "synchronizedMethodsQty"]
dados_tamanho1 = np.array([
    [[40, 40, 20], [40, 40, 20], [40, 40, 20], [80, 0, 20], [60, 0, 40], [100, 0, 0], [100, 0, 0], [100, 0, 0]], # [cite: 1]
    [[50, 50, 0], [66.7, 33.3, 0], [66.7, 33.3, 0], [100, 0, 0], [66.7, 16.7, 16.7], [100, 0, 0], [100, 0, 0], [100, 0, 0]], # [cite: 2]
    [[50, 33.3, 16.7], [50, 33.3, 16.7], [50, 16.7, 33.3], [83.3, 0, 16.7], [66.7, 0, 33.3], [100, 0, 0], [100, 0, 0], [100, 0, 0]], # [cite: 3]
    [[0, 50, 50], [50, 0, 50], [0, 50, 50], [50, 0, 50], [50, 50, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0]], # [cite: 4]
    [[66.7, 33.3, 0], [33.3, 66.7, 0], [66.7, 33.3, 0], [100, 0, 0], [33.3, 33.3, 33.3], [100, 0, 0], [100, 0, 0], [100, 0, 0]], # [cite: 5]
    [[0, 100, 0], [0, 100, 0], [33.3, 66.7, 0], [100, 0, 0], [33.3, 33.3, 33.3], [100, 0, 0], [100, 0, 0], [100, 0, 0]], # [cite: 6]
    [[60, 40, 0], [80, 20, 0], [60, 40, 0], [100, 0, 0], [60, 20, 20], [100, 0, 0], [100, 0, 0], [100, 0, 0]]  # [cite: 7]
])

# 4. Ocultação de Informações 
metricas_ocultacao = ["privateMethodsQty", "protectedMethodsQty", "defaultMethodsQty", "privateFieldsQty", "protectedFieldsQty", "defaultFieldsQty"]
dados_ocultacao = np.array([
    [[80, 0, 20], [100, 0, 0], [100, 0, 0], [40, 40, 20], [100, 0, 0], [100, 0, 0]], # [cite: 1]
    [[100, 0, 0], [100, 0, 0], [100, 0, 0], [83.3, 16.7, 0], [83.3, 16.7, 0], [100, 0, 0]], # [cite: 2]
    [[83.3, 0, 16.7], [100, 0, 0], [100, 0, 0], [50, 33.3, 16.7], [100, 0, 0], [100, 0, 0]], # [cite: 3]
    [[50, 0, 50], [100, 0, 0], [100, 0, 0], [0, 100, 0], [100, 0, 0], [100, 0, 0]], # [cite: 4]
    [[100, 0, 0], [100, 0, 0], [100, 0, 0], [33.3, 33.3, 33.3], [100, 0, 0], [100, 0, 0]], # [cite: 5]
    [[100, 0, 0], [100, 0, 0], [100, 0, 0], [33.3, 33.3, 33.3], [100, 0, 0], [100, 0, 0]], # [cite: 6]
    [[100, 0, 0], [100, 0, 0], [100, 0, 0], [60, 40, 0], [100, 0, 0], [100, 0, 0]]  # [cite: 7]
])
# 4. Tamanho 2
metricas_tamanho2 = ["totalFieldsQty", "publicFieldsQty", "finalFieldsQty", "staticFieldsQty", "synchronizedFieldsQty", "anonymousClassesQty", "innerClassesQty"]
dados_tamanho2 = np.array([
    [[60, 20, 20], [100, 0, 0], [80, 20, 0], [80, 20, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0]], # [cite: 1]
    [[66.7, 33.3, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0]], # [cite: 2]
    [[66.7, 16.7, 16.7], [100, 0, 0], [50, 50, 0], [83.3, 16.7, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0]], # [cite: 3]
    [[0, 100, 0], [100, 0, 0], [100, 0, 0], [50, 50, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0]],#  [cite: 4]
    [[66.7, 0, 33.3], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0]], # [cite: 5]
    [[66.7, 33.3, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0]], # [cite: 6]
    [[80, 20, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0]] # [cite: 7]
])

# 5. Tamanho 3
metricas_tamanho3 = ["numbersQty", "assignmentsQty", "stringLiteralsQty", "variablesQty", "lambdasQty", "uniqueWordsQty", "logStatementsQty", "modifiers"]
dados_tamanho3 = np.array([
    [[80, 0, 20], [40, 40, 20], [60, 0, 40], [40, 40, 20], [80, 0, 20], [60, 40, 0], [100, 0, 0], [80, 0, 20]],#  [cite: 1]
    [[66.7, 16.7, 16.7], [50, 50, 0], [50, 33.3, 16.7], [66.7, 33.3, 0], [83.3, 16.7, 0], [100, 0, 0], [100, 0, 0], [83.3, 0, 16.7]], # [cite: 2]
    [[66.7, 16.7, 16.7], [66.7, 16.7, 16.7], [66.7, 0, 33.3], [50, 33.3, 16.7], [66.7, 16.7, 16.7], [83.3, 0, 16.7], [100, 0, 0], [83.3, 0, 16.7]],#  [cite: 3]
    [[50, 0, 50], [0, 50, 50], [50, 0, 50], [50, 0, 50], [100, 0, 0], [50, 0, 50], [100, 0, 0], [100, 0, 0]], # [cite: 4]
    [[66.7, 0, 33.3], [33.3, 66.7, 0], [66.7, 33.3, 0], [0, 100, 0], [66.7, 33.3, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0]],#  [cite: 5]
    [[66.7, 0, 33.3], [0, 100, 0], [33.3, 0, 66.7], [33.3, 66.7, 0], [66.7, 33.3, 0], [33.3, 66.7, 0], [100, 0, 0], [100, 0, 0]],#  [cite: 6]
    [[60, 20, 20], [80, 20, 0], [60, 40, 0], [80, 20, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [80, 0, 20]] # [cite: 7]
])

# 6. Tamanho 4
metricas_tamanho4 = ["returnQty", "loopQty", "comparisonsQty", "tryCatchQty", "parenthesizedExpsQty", "mathOperationsQty", "maxNestedBlocksQty"]
dados_tamanho4 = np.array([
    [[40, 40, 20], [80, 20, 0], [100, 0, 0], [80, 20, 0], [100, 0, 0], [100, 0, 0], [80, 20, 0]], # [cite: 1]
    [[83.3, 16.7, 0], [83.3, 16.7, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [83.3, 16.7, 0], [66.7, 33.3, 0]], # [cite: 2]
    [[50, 16.7, 33.3], [83.3, 16.7, 0], [83.3, 16.7, 0], [83.3, 16.7, 0], [100, 0, 0], [83.3, 0, 16.7], [83.3, 16.7, 0]],#  [cite: 3]
    [[0, 50, 50], [50, 0, 50], [100, 0, 0], [50, 50, 0], [100, 0, 0], [50, 0, 50], [50, 50, 0]], # [cite: 4]
    [[33.3, 66.7, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [66.7, 33.3, 0]],#  [cite: 5]
    [[33.3, 66.7, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [33.3, 66.7, 0]],#  [cite: 6]
    [[80, 20, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0], [100, 0, 0]]#  [cite: 7]
])

# 7. Herança
metricas_heranca = ["dit", "noc", "nosi"]
dados_heranca = np.array([
    [[100, 0, 0], [100, 0, 0], [60, 20, 20]],#  [cite: 1]
    [[100, 0, 0], [100, 0, 0], [83.3, 16.7, 0]], # [cite: 2]
    [[100, 0, 0], [100, 0, 0], [16.7, 66.7, 16.7]],#  [cite: 3]
    [[100, 0, 0], [100, 0, 0], [50, 0, 50]], # [cite: 4]
    [[100, 0, 0], [100, 0, 0], [66.7, 33.3, 0]],#  [cite: 5]
    [[100, 0, 0], [100, 0, 0], [66.7, 33.3, 0]],#  [cite: 6]
    [[100, 0, 0], [100, 0, 0], [80, 20, 0]]#  [cite: 7]
])

# ================================================
# LISTA COMPLETA PARA ITERAÇÃO
# ================================================
grupos = [
    ('Coesão', metricas_coesao, dados_coesao),
    ('Acoplamento', metricas_acoplamento, dados_acoplamento),
    ('Tamanho 1', metricas_tamanho1, dados_tamanho1),
    ('Tamanho 2', metricas_tamanho2, dados_tamanho2),
    ('Tamanho 3', metricas_tamanho3, dados_tamanho3),
    ('Tamanho 4', metricas_tamanho4, dados_tamanho4),
    ('Ocultação de Informações', metricas_ocultacao, dados_ocultacao),
    ('Herança', metricas_heranca, dados_heranca)
]

# Gerar os gráficos
for nome, metricas, dados in grupos:
    criar_heatmap(nome, metricas, dados)
import matplotlib.pyplot as plt
import numpy as np
import seaborn as sns

# Configurações globais de visualização
modelos = ['CodeWhisperer', 'ChatGPT', 'Claude Sonnet', 'DeepSeek', 'Gemini', 'Gemini Plus', 'GitHub Copilot']
categorias_aval = ['Bom', 'Regular', 'Ruim']

def criar_heatmap(grupo_nome, metricas, dados_metricas):
    fig, axes = plt.subplots(1, 3, figsize=(22, 10), sharey=True)
    fig.suptitle(f'Métricas de {grupo_nome}', y=1.02, fontsize=16, fontweight='bold')
    
    for i, categoria in enumerate(categorias_aval):
        # Transpõe dados para eixos: Métricas (Y) x Modelos (X)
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

# =================================================================
# DADOS CONSOLIDADOS (ORDEM: CW, GPT, Claude, Deep, Gem, Gem+, Cop)
# =================================================================

# 1. Coesão 
metricas_coesao = ["lcom", "tcc", "lcc"]
dados_coesao = np.array([
    [[100,0,0], [0,0,100], [0,0,100]],          # CW
    [[100,0,0], [0,0,100], [0,0,100]],          # GPT
    [[100,0,0], [0,0,100], [0,0,100]],          # Claude
    [[75,0,25], [0,0,100], [0,0,100]],          # Deep
    [[80,0,20], [0,0,100], [0,0,100]],          # Gem
    [[100,0,0], [0,0,100], [0,0,100]],          # Gem+
    [[100,0,0], [0,0,100], [0,0,100]]           # Cop
])

# 2. Acoplamento 
metricas_acoplamento = ["cbo", "fanin", "fanout", "rfc"]
dados_acoplamento = np.array([
    [[100,0,0], [100,0,0], [100,0,0], [66.7,33.3,0]], # CW
    [[100,0,0], [100,0,0], [100,0,0], [100,0,0]],      # GPT
    [[100,0,0], [100,0,0], [100,0,0], [33.3,66.7,0]], # Claude
    [[100,0,0], [75,25,0], [100,0,0], [50,50,0]],      # Deep
    [[100,0,0], [100,0,0], [100,0,0], [80,20,0]],      # Gem
    [[100,0,0], [100,0,0], [100,0,0], [100,0,0]],      # Gem+
    [[100,0,0], [100,0,0], [100,0,0], [66.7,33.3,0]]  # Cop
])

# 3. Tamanho 1 
metricas_tamanho1 = ["wmc", "loc", "totalMethodsQty", "staticMethodsQty", "publicMethodsQty", "abstractMethodsQty", "finalMethodsQty", "synchronizedMethodsQty"]
dados_tamanho1 = np.array([
    [[33.3,66.7,0], [33.3,66.7,0], [66.7,33.3,0], [100,0,0], [33.3,66.7,0], [100,0,0], [100,0,0], [100,0,0]], # CW
    [[100,0,0], [50,50,0], [100,0,0], [100,0,0], [50,50,0], [100,0,0], [100,0,0], [100,0,0]],               # GPT
    [[33.3,66.7,0], [33.3,66.7,0], [66.7,33.3,0], [100,0,0], [66.7,33.3,0], [100,0,0], [100,0,0], [100,0,0]], # Claude
    [[0,75,25], [0,100,0], [0,100,0], [75,0,25], [25,50,25], [100,0,0], [100,0,0], [100,0,0]],                # Deep
    [[60,40,0], [60,40,0], [100,0,0], [100,0,0], [40,60,0], [100,0,0], [100,0,0], [100,0,0]],                # Gem
    [[50,50,0], [0,100,0], [50,50,0], [100,0,0], [50,50,0], [100,0,0], [100,0,0], [100,0,0]],                # Gem+
    [[33.3,66.7,0], [33.3,66.7,0], [66.7,33.3,0], [100,0,0], [66.7,33.3,0], [100,0,0], [100,0,0], [100,0,0]] # Cop
])

# 4. Tamanho 2 
metricas_tamanho2 = ["totalFieldsQty", "publicFieldsQty", "finalFieldsQty", "staticFieldsQty", "synchronizedFieldsQty", "anonymousClassesQty", "innerClassesQty"]
dados_tamanho2 = np.array([
    [[100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0]], # CW
    [[100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0]], # GPT
    [[66.7,33.3,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0]], # Claude
    [[50,50,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0]], # Deep
    [[100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0]], # Gem
    [[100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0]], # Gem+
    [[100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0]]  # Cop
])

# 5. Tamanho 3 
metricas_tamanho3 = ["numbersQty", "assignmentsQty", "stringLiteralsQty", "variablesQty", "lambdasQty", "uniqueWordsQty", "logStatementsQty", "modifiers"]
dados_tamanho3 = np.array([
    [[66.7,33.3,0], [66.7,33.3,0], [33.3,66.7,0], [66.7,33.3,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0]], # CW
    [[50,50,0], [50,50,0], [0,100,0], [50,50,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0]],                # GPT
    [[66.7,33.3,0], [66.7,33.3,0], [0,33.3,66.7], [66.7,33.3,0], [100,0,0], [66.7,33.3,0], [100,0,0], [100,0,0]], # Claude
    [[50,0,50], [0,100,0], [50,0,50], [25,75,0], [100,0,0], [50,50,0], [100,0,0], [100,0,0]],                # Deep
    [[80,20,0], [80,20,0], [20,40,40], [80,20,0], [100,0,0], [80,20,0], [100,0,0], [100,0,0]],                # Gem
    [[50,50,0], [100,0,0], [0,100,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0]],               # Gem+
    [[66.7,33.3,0], [66.7,33.3,0], [33.3,66.7,0], [66.7,33.3,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0]] # Cop
])

# 6. Tamanho 4 
metricas_tamanho4 = ["returnQty", "loopQty", "comparisonsQty", "tryCatchQty", "parenthesizedExpsQty", "mathOperationsQty", "maxNestedBlocksQty"]
dados_tamanho4 = np.array([
    [[33.3,66.7,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [66.7,33.3,0], [66.7,33.3,0]], # CW
    [[100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [50,50,0]],             # GPT
    [[66.7,33.3,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [66.7,33.3,0], [66.7,33.3,0]], # Claude
    [[25,25,50], [75,25,0], [100,0,0], [100,0,0], [100,0,0], [75,0,25], [50,50,0]],            # Deep
    [[40,60,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [80,20,0], [60,40,0]],             # Gem
    [[100,0,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [50,50,0], [50,50,0]],            # Gem+
    [[66.7,33.3,0], [100,0,0], [100,0,0], [100,0,0], [100,0,0], [66.7,33.3,0], [33.3,66.7,0]] # Cop
])

# 7. Ocultação 
metricas_ocultacao = ["privateMethodsQty", "protectedMethodsQty", "defaultMethodsQty", "privateFieldsQty", "protectedFieldsQty", "defaultFieldsQty"]
dados_ocultacao = np.array([
    [[100,0,0], [100,0,0], [100,0,0], [33.3,66.7,0], [100,0,0], [100,0,0]], # CW
    [[100,0,0], [100,0,0], [100,0,0], [50,50,0], [100,0,0], [100,0,0]],      # GPT
    [[100,0,0], [100,0,0], [100,0,0], [33.3,66.7,0], [100,0,0], [100,0,0]], # Claude
    [[75,0,25], [100,0,0], [100,0,0], [0,75,25], [100,0,0], [100,0,0]],      # Deep
    [[100,0,0], [100,0,0], [100,0,0], [40,60,0], [100,0,0], [100,0,0]],      # Gem
    [[100,0,0], [100,0,0], [100,0,0], [50,50,0], [100,0,0], [100,0,0]],      # Gem+
    [[100,0,0], [100,0,0], [100,0,0], [66.7,33.3,0], [100,0,0], [100,0,0]]  # Cop
])

# 8. Herança 
metricas_heranca = ["dit", "noc", "nosi"]
dados_heranca = np.array([
    [[100,0,0], [100,0,0], [100,0,0]], # CW
    [[100,0,0], [100,0,0], [100,0,0]], # GPT
    [[100,0,0], [100,0,0], [100,0,0]], # Claude
    [[100,0,0], [100,0,0], [50,25,25]], # Deep
    [[100,0,0], [100,0,0], [100,0,0]], # Gem
    [[100,0,0], [100,0,0], [100,0,0]], # Gem+
    [[100,0,0], [100,0,0], [100,0,0]]  # Cop
])

# ================================================
# LISTA DE GRUPOS E EXECUÇÃO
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

for nome, metricas, dados in grupos:
    criar_heatmap(nome, metricas, dados)
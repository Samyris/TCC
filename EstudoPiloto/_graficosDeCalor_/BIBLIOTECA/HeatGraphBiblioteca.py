import matplotlib.pyplot as plt
import numpy as np
import seaborn as sns

# Configurações globais de visualização
modelos = ['CodeWhisperer', 'ChatGPT', 'Claude Sonnet', 'DeepSeek', 'Gemini', 'Gemini Plus', 'GitHub Copilot']
categorias_aval = ['Bom', 'Regular', 'Ruim']

def criar_heatmap(grupo_nome, metricas, dados_metricas):
    """
    Gera heatmaps comparativos para um grupo de métricas.
    """
    fig, axes = plt.subplots(1, 3, figsize=(22, 10), sharey=True)
    fig.suptitle(f'Métricas de {grupo_nome}', y=1.02, fontsize=16, fontweight='bold')
    
    for i, categoria in enumerate(categorias_aval):
        # Transpõe os dados para: Métricas (Eixo Y) x Modelos (Eixo X)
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

# 1. Coesão [cite: 3, 4, 5, 6, 7, 8, 9]
metricas_coesao = ["lcom", "tcc", "lcc"]
dados_coesao = np.array([
    [[100,0,0],[0,0,100],[0,0,100]],          # AWS CodeWhisperer [cite: 3]
    [[100,0,0],[0,0,100],[0,0,100]],          # ChatGPT [cite: 4]
    [[68.8,0,31.3],[0,0,100],[0,0,100]],      # Claude Sonnet [cite: 5]
    [[40,0,60],[0,0,100],[0,0,100]],          # DeepSeek [cite: 6]
    [[75,0,25],[0,0,100],[0,0,100]],          # Gemini [cite: 7]
    [[75,0,25],[0,0,100],[0,0,100]],          # Gemini Plus [cite: 8]
    [[100,0,0],[0,0,100],[0,0,100]]           # GitHub Copilot [cite: 9]
])

# 2. Acoplamento [cite: 3, 4, 5, 6, 7, 8, 9]
metricas_acoplamento = ["cbo", "fanin", "fanout", "rfc", "nosi"]
dados_acoplamento = np.array([
    [[100,0,0],[60,40,0],[100,0,0],[80,20,0],[100,0,0]],       # CW [cite: 3]
    [[100,0,0],[100,0,0],[100,0,0],[80,20,0],[100,0,0]],      # GPT [cite: 4]
    [[93.8,6.3,0],[56.3,43.8,0],[93.8,6.3,0],[37.5,56.3,6.3],[37.5,43.8,18.8]], # Claude [cite: 5]
    [[100,0,0],[100,0,0],[100,0,0],[80,0,20],[60,40,0]],      # Deep [cite: 6]
    [[100,0,0],[100,0,0],[100,0,0],[75,0,25],[100,0,0]],      # Gem [cite: 7]
    [[100,0,0],[100,0,0],[100,0,0],[75,0,25],[100,0,0]],      # Gem+ [cite: 8]
    [[100,0,0],[60,40,0],[100,0,0],[80,20,0],[100,0,0]]       # Cop [cite: 9]
])

# 3. Tamanho 1 [cite: 3, 4, 5, 6, 7, 8, 9]
metricas_tamanho1 = ["wmc", "loc", "totalMethodsQty", "staticMethodsQty", "publicMethodsQty", "abstractMethodsQty", "finalMethodsQty", "synchronizedMethodsQty"]
dados_tamanho1 = np.array([
    [[60,40,0],[80,20,0],[80,20,0],[100,0,0],[20,80,0],[100,0,0],[100,0,0],[100,0,0]], # CW [cite: 3]
    [[80,20,0],[80,20,0],[100,0,0],[100,0,0],[40,60,0],[100,0,0],[100,0,0],[100,0,0]], # GPT [cite: 4]
    [[18.8,68.8,12.5],[37.5,56.3,6.3],[43.8,50,6.3],[81.3,12.5,6.3],[31.3,56.3,12.5],[100,0,0],[100,0,0],[100,0,0]], # Claude [cite: 5]
    [[20,40,40],[20,60,20],[20,20,60],[100,0,0],[40,0,60],[100,0,0],[100,0,0],[100,0,0]], # Deep [cite: 6]
    [[75,25,0],[75,25,0],[75,25,0],[100,0,0],[25,75,0],[100,0,0],[100,0,0],[100,0,0]], # Gem [cite: 7]
    [[75,25,0],[75,0,25],[50,50,0],[100,0,0],[50,50,0],[100,0,0],[100,0,0],[100,0,0]], # Gem+ [cite: 8]
    [[80,20,0],[80,20,0],[100,0,0],[100,0,0],[40,60,0],[100,0,0],[100,0,0],[100,0,0]]  # Cop [cite: 9]
])

# 4. Tamanho 2 [cite: 3, 4, 5, 6, 7, 8, 9]
metricas_tamanho2 = ["totalFieldsQty", "publicFieldsQty", "finalFieldsQty", "staticFieldsQty", "synchronizedFieldsQty", "anonymousClassesQty", "innerClassesQty"]
dados_tamanho2 = np.array([
    [[40,40,20],[100,0,0],[80,20,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]], # CW [cite: 3]
    [[40,40,20],[100,0,0],[80,20,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]], # GPT [cite: 4]
    [[62.5,12.5,25],[93.8,0,6.3],[87.5,6.3,6.3],[87.5,6.3,6.3],[100,0,0],[100,0,0],[100,0,0]], # Claude [cite: 5]
    [[20,0,80],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]], # Deep [cite: 6]
    [[25,75,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]], # Gem [cite: 7]
    [[25,75,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[75,25,0]], # Gem+ [cite: 8]
    [[40,60,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]]  # Cop [cite: 9]
])

# 5. Tamanho 3 [cite: 3, 4, 5, 6, 7, 8, 9]
metricas_tamanho3 = ["numbersQty", "assignmentsQty", "stringLiteralsQty", "variablesQty", "lambdasQty", "uniqueWordsQty", "logStatementsQty", "modifiers"]
dados_tamanho3 = np.array([
    [[80,20,0],[60,40,0],[20,60,20],[60,40,0],[80,20,0],[100,0,0],[100,0,0],[100,0,0]], # CW [cite: 3]
    [[80,20,0],[60,40,0],[60,40,0],[60,40,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]], # GPT [cite: 4]
    [[68.8,18.8,12.5],[25,75,0],[25,31.3,43.8],[25,68.8,6.3],[93.8,6.3,0],[68.8,31.3,0],[100,0,0],[100,0,0]], # Claude [cite: 5]
    [[60,20,20],[20,40,40],[40,40,20],[20,60,20],[100,0,0],[80,0,20],[100,0,0],[100,0,0]], # Deep [cite: 6]
    [[75,25,0],[75,25,0],[75,0,25],[75,0,25],[75,25,0],[75,25,0],[100,0,0],[100,0,0]], # Gem [cite: 7]
    [[50,50,0],[75,25,0],[50,25,25],[75,25,0],[75,25,0],[75,25,0],[100,0,0],[25,75,0]], # Gem+ [cite: 8]
    [[80,20,0],[60,40,0],[40,60,0],[60,40,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0]]  # Cop [cite: 9]
])

# 6. Tamanho 4 [cite: 3, 4, 5, 6, 7, 8, 9]
metricas_tamanho4 = ["returnQty", "loopQty", "comparisonsQty", "tryCatchQty", "parenthesizedExpsQty", "mathOperationsQty", "maxNestedBlocksQty"]
dados_tamanho4 = np.array([
    [[20,80,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[80,20,0],[100,0,0]], # CW [cite: 3]
    [[40,60,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[80,20,0]], # GPT [cite: 4]
    [[37.5,31.3,31.3],[100,0,0],[87.5,12.5,0],[100,0,0],[93.8,6.3,0],[62.5,25,12.5],[62.5,37.5,0]], # Claude [cite: 5]
    [[20,20,60],[80,0,20],[80,0,20],[100,0,0],[100,0,0],[80,0,20],[60,40,0]], # Deep [cite: 6]
    [[50,50,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[75,25,0]], # Gem [cite: 7]
    [[50,50,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[75,25,0]], # Gem+ [cite: 8]
    [[60,40,0],[100,0,0],[100,0,0],[100,0,0],[100,0,0],[80,20,0],[80,20,0]]  # Cop [cite: 9]
])

# 7. Ocultação [cite: 3, 4, 5, 6, 7, 8, 9]
metricas_ocultacao = ["privateMethodsQty", "protectedMethodsQty", "defaultMethodsQty", "privateFieldsQty", "protectedFieldsQty", "defaultFieldsQty"]
dados_ocultacao = np.array([
    [[100,0,0],[100,0,0],[100,0,0],[20,60,20],[100,0,0],[100,0,0]], # CW [cite: 3]
    [[100,0,0],[100,0,0],[100,0,0],[20,60,20],[100,0,0],[100,0,0]], # GPT [cite: 4]
    [[93.8,6.3,0],[100,0,0],[100,0,0],[50,31.3,18.8],[100,0,0],[100,0,0]], # Claude [cite: 5]
    [[80,0,20],[100,0,0],[100,0,0],[20,0,80],[100,0,0],[100,0,0]], # Deep [cite: 6]
    [[100,0,0],[100,0,0],[100,0,0],[0,100,0],[100,0,0],[100,0,0]], # Gem [cite: 7]
    [[100,0,0],[100,0,0],[100,0,0],[0,100,0],[100,0,0],[100,0,0]], # Gem+ [cite: 8]
    [[100,0,0],[100,0,0],[100,0,0],[20,80,0],[100,0,0],[100,0,0]]  # Cop [cite: 9]
])

# 8. Herança [cite: 3, 4, 5, 6, 7, 8, 9]
metricas_heranca = ["dit", "noc"]
dados_heranca = np.array([
    [[100,0,0],[100,0,0]], # CW [cite: 3]
    [[100,0,0],[100,0,0]], # GPT [cite: 4]
    [[100,0,0],[100,0,0]], # Claude [cite: 5]
    [[100,0,0],[100,0,0]], # Deep [cite: 6]
    [[100,0,0],[100,0,0]], # Gem [cite: 7]
    [[100,0,0],[100,0,0]], # Gem+ [cite: 8]
    [[100,0,0],[100,0,0]]  # Cop [cite: 9]
])

# ================================================
# LISTA DE GRUPOS E GERAÇÃO DOS GRÁFICOS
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
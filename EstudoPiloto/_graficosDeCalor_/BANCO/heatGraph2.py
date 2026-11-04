import matplotlib.pyplot as plt
import numpy as np
import seaborn as sns

# Nome da IAG para o título
modelo_nome = "AWS CodeWhisperer (Pós-Prompt)"
categorias_aval = ['Bom', 'Regular', 'Ruim']

def criar_heatmap_individual(grupo_nome, metricas, dados_iag):
    """
    Gera heatmaps individuais para uma única IAG.
    dados_iag deve ter o formato (num_metricas, 3)
    """
    fig, axes = plt.subplots(1, 3, figsize=(12, 6), sharey=True)
    fig.suptitle(f'Métricas de {grupo_nome} - {modelo_nome}', y=1.05, fontsize=14, fontweight='bold')
    
    for i, categoria in enumerate(categorias_aval):
        # Seleciona os dados da categoria e transforma em uma coluna (N x 1)
        dados_coluna = dados_iag[:, i].reshape(-1, 1)
        
        sns.heatmap(
            dados_coluna,
            annot=True,
            fmt=".1f",
            cmap="YlGn" if i == 0 else "YlOrBr" if i == 1 else "OrRd",
            vmin=0,
            vmax=100,
            ax=axes[i],
            cbar=False,
            linewidths=0.5,
            linecolor='white'
        )
        
        axes[i].set_title(f'Avaliação: {categoria}')
        axes[i].set_xticks([]) # Remove marcações do eixo X por ser apenas um modelo
        
        if i == 0:
            axes[i].set_ylabel('Métricas')
            axes[i].set_yticklabels(metricas, rotation=0)
        else:
            axes[i].set_ylabel('')

    plt.tight_layout()
    plt.show()

# =================================================================
# DADOS DA IAG (Substitua pelos valores gerados pelo novo prompt)
# =================================================================

# Coesão (Exemplo do arquivo original) 
metricas_coesao = ["lcom", "tcc", "lcc"]
dados_coesao = np.array([
    [100, 0, 0],   # lcom
    [0, 0, 100],   # tcc
    [0, 0, 100]    # lcc
])

# Tamanho 4 (Exemplo com os valores que você enviou após o prompt melhorado)
metricas_tamanho4 = ["returnQty", "loopQty", "comparisonsQty", "tryCatchQty", "parenthesizedExpsQty", "mathOperationsQty", "maxNestedBlocksQty"]
# Note a melhora no returnQty de 20% para 75% Bom comparado ao original 
dados_tamanho4 = np.array([
    [75, 25, 0],   # returnQty
    [100, 0, 0],   # loopQty
    [75, 25, 0],   # comparisonsQty
    [100, 0, 0],   # tryCatchQty
    [100, 0, 0],   # parenthesizedExpsQty
    [75, 25, 0],   # mathOperationsQty
    [75, 25, 0]    # maxNestedBlocksQty
])

# Gerar os Heatmaps
criar_heatmap_individual('Coesão', metricas_coesao, dados_coesao)
criar_heatmap_individual('Tamanho 4', metricas_tamanho4, dados_tamanho4)
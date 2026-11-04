import os
import re
import csv

# --- Configurações Básicas ---
BASE_V1 = r"C:\Users\Samyris\Documents\CEFET\TCCII\TCC"
BASE_V3 = r"C:\Users\Samyris\Documents\CEFET\TCCII\TCC_3VERSION"

SISTEMAS = ["BANCO", "BIBLIOTECA", "ESTACIONAMENTO", "ESTOQUE", "FINANCAS", "GERENCIADORPROJETOS", "RESTAURANTE", "RPG"]
IAGS = ["AWSCodeWhisperer", "ChatGpt", "ClaudeSonnet", "DeepSeek", "Gemini", "GeminiPlus", "GitHubCopilot"]

def analisar_arquivo(caminho_arquivo):
    """Analisa um arquivo e retorna métricas estruturais básicas (foco em Java)."""
    if not os.path.exists(caminho_arquivo):
        return {"linhas_totais": 0, "linhas_codigo": 0, "classes": 0, "metodos": 0}

    try:
        with open(caminho_arquivo, 'r', encoding='utf-8') as f:
            conteudo = f.read()

        linhas = conteudo.split('\n')
        linhas_totais = len(linhas)
        linhas_codigo = sum(1 for linha in linhas if linha.strip() and not linha.strip().startswith('//'))
        classes = len(re.findall(r'\b(?:class|interface|enum)\s+\w+\b', conteudo))
        metodos = len(re.findall(r'\b(?:public|protected|private)\s+(?:[\w\<\>\[\]]+\s+)+(\w+)\s*\([^)]*\)\s*(?:throws\s+[\w\s,]+)?\s*\{', conteudo))

        return {
            "linhas_totais": linhas_totais,
            "linhas_codigo": linhas_codigo,
            "classes": classes,
            "metodos": metodos
        }
    except Exception as e:
        return {"linhas_totais": 0, "linhas_codigo": 0, "classes": 0, "metodos": 0}

def processar_resumo_por_sistema():
    """Calcula a média das métricas estruturais por Sistema, consolidando as IAGs."""
    resumo = {}

    for sistema in SISTEMAS:
        # Inicializa os totalizadores para o sistema
        resumo[sistema] = {
            "V1_Linhas": 0, "V3_Linhas": 0,
            "V1_Codigo": 0, "V3_Codigo": 0,
            "V1_Classes": 0, "V3_Classes": 0,
            "V1_Metodos": 0, "V3_Metodos": 0
        }

        for iag in IAGS:
            dir_v1 = os.path.join(BASE_V1, sistema, iag)
            dir_v3 = os.path.join(BASE_V3, sistema, iag)

            arquivos_dir1 = set()
            if os.path.exists(dir_v1):
                for root, _, files in os.walk(dir_v1):
                    for file in files:
                        if file.endswith('.java'):
                            arquivos_dir1.add(os.path.relpath(os.path.join(root, file), dir_v1))

            arquivos_dir3 = set()
            if os.path.exists(dir_v3):
                for root, _, files in os.walk(dir_v3):
                    for file in files:
                        if file.endswith('.java'):
                            arquivos_dir3.add(os.path.relpath(os.path.join(root, file), dir_v3))

            todos_arquivos = arquivos_dir1.union(arquivos_dir3)

            # Soma todas as métricas de todos os arquivos gerados para esta IAG neste Sistema
            for arquivo in todos_arquivos:
                caminho_arq1 = os.path.join(dir_v1, arquivo)
                caminho_arq3 = os.path.join(dir_v3, arquivo)

                m1 = analisar_arquivo(caminho_arq1)
                m3 = analisar_arquivo(caminho_arq3)

                resumo[sistema]["V1_Linhas"] += m1["linhas_totais"]
                resumo[sistema]["V3_Linhas"] += m3["linhas_totais"]
                resumo[sistema]["V1_Codigo"] += m1["linhas_codigo"]
                resumo[sistema]["V3_Codigo"] += m3["linhas_codigo"]
                resumo[sistema]["V1_Classes"] += m1["classes"]
                resumo[sistema]["V3_Classes"] += m3["classes"]
                resumo[sistema]["V1_Metodos"] += m1["metodos"]
                resumo[sistema]["V3_Metodos"] += m3["metodos"]

    # Prepara os dados calculando a Média (Total dividido pelo número de IAGs)
    dados_exportacao = []
    num_iags = len(IAGS)

    for sistema, dados in resumo.items():
        dados_exportacao.append({
            "Sistema": sistema,
            
            # Médias de Linhas
            "Media_V1_Linhas": round(dados["V1_Linhas"] / num_iags, 1),
            "Media_V3_Linhas": round(dados["V3_Linhas"] / num_iags, 1),
            "Delta_Linhas": round((dados["V3_Linhas"] - dados["V1_Linhas"]) / num_iags, 1),
            
            # Médias de Linhas de Código Úteis
            "Media_V1_Codigo": round(dados["V1_Codigo"] / num_iags, 1),
            "Media_V3_Codigo": round(dados["V3_Codigo"] / num_iags, 1),
            "Delta_Codigo": round((dados["V3_Codigo"] - dados["V1_Codigo"]) / num_iags, 1),
            
            # Médias de Classes
            "Media_V1_Classes": round(dados["V1_Classes"] / num_iags, 1),
            "Media_V3_Classes": round(dados["V3_Classes"] / num_iags, 1),
            "Delta_Classes": round((dados["V3_Classes"] - dados["V1_Classes"]) / num_iags, 1),
            
            # Médias de Métodos
            "Media_V1_Metodos": round(dados["V1_Metodos"] / num_iags, 1),
            "Media_V3_Metodos": round(dados["V3_Metodos"] / num_iags, 1),
            "Delta_Metodos": round((dados["V3_Metodos"] - dados["V1_Metodos"]) / num_iags, 1),
        })

    return dados_exportacao

def main():
    print("Iniciando agrupamento macro por sistema...")
    resultados = processar_resumo_por_sistema()

    nome_csv = "resumo_geral_por_sistema.csv"
    colunas = ["Sistema", 
               "Media_V1_Linhas", "Media_V3_Linhas", "Delta_Linhas", 
               "Media_V1_Codigo", "Media_V3_Codigo", "Delta_Codigo", 
               "Media_V1_Classes", "Media_V3_Classes", "Delta_Classes", 
               "Media_V1_Metodos", "Media_V3_Metodos", "Delta_Metodos"]

    with open(nome_csv, 'w', newline='', encoding='utf-8') as csvfile:
        writer = csv.DictWriter(csvfile, fieldnames=colunas, delimiter=';')
        writer.writeheader()
        writer.writerows(resultados)

    print(f"Resumo concluído com sucesso! Salvo em: {os.path.abspath(nome_csv)}")
    print("Este arquivo mostrará a média geral de tamanho e complexidade de cada sistema, ignorando as particularidades de cada IAG.")

if __name__ == "__main__":
    main()
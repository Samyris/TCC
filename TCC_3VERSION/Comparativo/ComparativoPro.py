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
        
        # Conta linhas que não são apenas espaço em branco ou comentários soltos (//)
        linhas_codigo = sum(1 for linha in linhas if linha.strip() and not linha.strip().startswith('//'))

        # Heurística para contar classes, interfaces ou enums
        classes = len(re.findall(r'\b(?:class|interface|enum)\s+\w+\b', conteudo))

        # Heurística para contar métodos (foco em public/private/protected)
        metodos = len(re.findall(r'\b(?:public|protected|private)\s+(?:[\w\<\>\[\]]+\s+)+(\w+)\s*\([^)]*\)\s*(?:throws\s+[\w\s,]+)?\s*\{', conteudo))

        return {
            "linhas_totais": linhas_totais,
            "linhas_codigo": linhas_codigo,
            "classes": classes,
            "metodos": metodos
        }
    except Exception as e:
        print(f"Erro ao ler {caminho_arquivo}: {e}")
        return {"linhas_totais": 0, "linhas_codigo": 0, "classes": 0, "metodos": 0}

def processar_todas_avaliacoes():
    """Percorre todos os sistemas e IAGs, comparando os arquivos .java."""
    dados_exportacao = []

    for sistema in SISTEMAS:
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

            for arquivo in todos_arquivos:
                caminho_arq1 = os.path.join(dir_v1, arquivo)
                caminho_arq3 = os.path.join(dir_v3, arquivo)

                metricas1 = analisar_arquivo(caminho_arq1)
                metricas3 = analisar_arquivo(caminho_arq3)

                status = "Modificado"
                if arquivo not in arquivos_dir1:
                    status = "Apenas na V3"
                elif arquivo not in arquivos_dir3:
                    status = "Apenas na V1"

                dados_exportacao.append({
                    "Sistema": sistema,
                    "IAG": iag,
                    "Arquivo": arquivo,
                    "Status": status,
                    "V1_Linhas": metricas1["linhas_totais"],
                    "V3_Linhas": metricas3["linhas_totais"],
                    "Diff_Linhas": metricas3["linhas_totais"] - metricas1["linhas_totais"],
                    "V1_Codigo": metricas1["linhas_codigo"],
                    "V3_Codigo": metricas3["linhas_codigo"],
                    "Diff_Codigo": metricas3["linhas_codigo"] - metricas1["linhas_codigo"],
                    "V1_Classes": metricas1["classes"],
                    "V3_Classes": metricas3["classes"],
                    "Diff_Classes": metricas3["classes"] - metricas1["classes"],
                    "V1_Metodos": metricas1["metodos"],
                    "V3_Metodos": metricas3["metodos"],
                    "Diff_Metodos": metricas3["metodos"] - metricas1["metodos"]
                })

    return dados_exportacao

def main():
    print("Iniciando análise estrutural de todos os diretórios...")
    resultados = processar_todas_avaliacoes()

    nome_csv = "comparacao_estrutural_codigo.csv"
    colunas = ["Sistema", "IAG", "Arquivo", "Status", 
               "V1_Linhas", "V3_Linhas", "Diff_Linhas", 
               "V1_Codigo", "V3_Codigo", "Diff_Codigo", 
               "V1_Classes", "V3_Classes", "Diff_Classes", 
               "V1_Metodos", "V3_Metodos", "Diff_Metodos"]

    with open(nome_csv, 'w', newline='', encoding='utf-8') as csvfile:
        writer = csv.DictWriter(csvfile, fieldnames=colunas, delimiter=';')
        writer.writeheader()
        writer.writerows(resultados)

    print(f"Análise concluída com sucesso! Os resultados foram salvos em: {os.path.abspath(nome_csv)}")
    print("Abra o arquivo CSV no Excel para verificar as diferenças detalhadas de cada arquivo gerado.")

if __name__ == "__main__":
    main()
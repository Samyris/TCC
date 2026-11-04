import os
import re

def analyze_java_file(filepath):
    """Analisa um arquivo Java para contar linhas, classes e métodos."""
    with open(filepath, 'r', encoding='utf-8', errors='ignore') as f:
        lines = f.readlines()
        content = "".join(lines)

    # Contagem de linhas (removendo linhas vazias)
    loc = len([line for line in lines if line.strip()])

    # Regex para Classes: Procura pela palavra 'class' seguida pelo nome
    classes = len(re.findall(r'\bclass\s+\w+', content))

    # Regex para Métodos: Procura por modificadores de acesso e parênteses
    # Captura padrões comuns como 'public void teste()' ou 'static int soma(int a)'
    methods = len(re.findall(r'(?:public|protected|private|static|\s) +[\w\<\>\[\]]+\s+(\w+) *\([^\)]*\) *\{', content))

    return {"loc": loc, "classes": classes, "methods": methods}

def get_dir_metrics(directory):
    """Soma as métricas de todos os arquivos .java dentro de um diretório."""
    total_metrics = {"loc": 0, "classes": 0, "methods": 0}
    
    if not os.path.exists(directory):
        return None

    for root, _, files in os.walk(directory):
        for file in files:
            if file.endswith('.java'):
                file_path = os.path.join(root, file)
                metrics = analyze_java_file(file_path)
                total_metrics["loc"] += metrics["loc"]
                total_metrics["classes"] += metrics["classes"]
                total_metrics["methods"] += metrics["methods"]
                
    return total_metrics

# Configurações de caminhos base
base_path_1 = r"C:\Users\Samyris\Documents\CEFET\TCCII\TCC"
base_path_2 = r"C:\Users\Samyris\Documents\CEFET\TCCII\TCC_3VERSION"

sistemas = ["BANCO", "BIBLIOTECA", "ESTACIONAMENTO", "ESTOQUE", "FINANCAS", "GERENCIADORPROJETOS", "RESTAURANTE", "RPG"]
iags = ["AWSCodeWhisperer", "ChatGpt", "ClaudeSonnet", "DeepSeek", "Gemini", "GeminiPlus", "GitHubCopilot"]

print(f"{'Sistema':<20} | {'IAG':<18} | {'Δ Linhas':<10} | {'Δ Classes':<10} | {'Δ Métodos':<10}")
print("-" * 80)

for sistema in sistemas:
    for iag in iags:
        # Monta o caminho dinamicamente
        path_v1 = os.path.join(base_path_1, sistema, iag)
        path_v2 = os.path.join(base_path_2, sistema, iag)

        m1 = get_dir_metrics(path_v1)
        m2 = get_dir_metrics(path_v2)

        if m1 and m2:
            diff_loc = m2["loc"] - m1["loc"]
            diff_classes = m2["classes"] - m1["classes"]
            diff_methods = m2["methods"] - m1["methods"]

            print(f"{sistema:<20} | {iag:<18} | {diff_loc:+10} | {diff_classes:+10} | {diff_methods:+10}")
# 📋 Gerenciador de Projetos — Terminal Java

Aplicação de gerenciamento de projetos estilo Kanban, 100% no terminal, feita em Java puro (sem dependências externas).

## 🚀 Como executar

### Pré-requisito
- Java 11 ou superior instalado (`java -version`)

### Linux / macOS
```bash
chmod +x run.sh
./run.sh
```

### Windows
```
run.bat
```

### Direto com java
```bash
java -Dfile.encoding=UTF-8 -jar project-manager.jar
```

## 🗂️ Funcionalidades

| Recurso       | Operações disponíveis                        |
|---------------|----------------------------------------------|
| **Quadros**   | Criar, Listar, Visualizar, Atualizar, Excluir |
| **Listas**    | Criar, Listar, Atualizar, Excluir             |
| **Cartões**   | Criar, Listar, Detalhar, Atualizar, Excluir, Mover |

- Visualização Kanban colorida no terminal
- Alerta de cartões atrasados (⚠)
- Status dos cartões: Pendente / Em Andamento / Concluído
- IDs únicos gerados automaticamente

## 🏗️ Estrutura do Projeto

```
src/
└── main/java/com/projectmanager/
    ├── Main.java                   ← Ponto de entrada
    ├── model/
    │   ├── Board.java              ← Quadro
    │   ├── BoardList.java          ← Lista
    │   └── Card.java               ← Cartão
    ├── repository/
    │   └── ProjectRepository.java  ← Armazenamento em memória
    ├── service/
    │   └── ProjectService.java     ← Regras de negócio
    └── ui/
        ├── MainCLI.java            ← Interface de menus
        └── TerminalRenderer.java   ← Renderização colorida
```

## 🔨 Compilar do zero

```bash
mkdir out
find src -name "*.java" > sources.txt
javac -d out @sources.txt
jar cfe project-manager.jar com.projectmanager.Main -C out .
```

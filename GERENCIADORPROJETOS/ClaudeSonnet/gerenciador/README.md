# Kanflow — Gerenciador de Projetos em Java

Aplicação de linha de comando (CLI) para gerenciar projetos no estilo Kanban.

## Requisitos

- Java 11 ou superior (JDK, não apenas JRE)
- Terminal com suporte a cores ANSI (Linux, macOS, Windows Terminal)

## Como executar

```bash
# 1. Entre na pasta do projeto
cd gerenciador

# 2. Dê permissão ao script (Linux/macOS)
chmod +x run.sh

# 3. Execute
./run.sh
```

### Compilação manual

```bash
mkdir -p out

javac -d out \
  src/model/Board.java \
  src/model/TaskList.java \
  src/model/Card.java \
  src/repository/IdGenerator.java \
  src/repository/BoardRepository.java \
  src/service/BoardService.java \
  src/ui/ConsoleUI.java \
  src/Main.java

java -cp out Main
```

## Estrutura do projeto

```
gerenciador/
├── run.sh                        ← Script de build e execução
├── README.md
└── src/
    ├── Main.java                 ← Ponto de entrada
    ├── model/
    │   ├── Board.java            ← Entidade Quadro
    │   ├── TaskList.java         ← Entidade Lista
    │   └── Card.java             ← Entidade Cartão
    ├── repository/
    │   ├── BoardRepository.java  ← Armazenamento em memória
    │   └── IdGenerator.java      ← Gerador de IDs únicos
    ├── service/
    │   └── BoardService.java     ← Regras de negócio
    └── ui/
        └── ConsoleUI.java        ← Interface de linha de comando
```

## Funcionalidades

### Quadros
- ✅ Criar quadro (nome + descrição)
- ✅ Listar todos os quadros
- ✅ Visualizar quadro completo (com listas e cartões)
- ✅ Atualizar nome e descrição
- ✅ Excluir quadro (com confirmação)

### Listas
- ✅ Criar lista em um quadro
- ✅ Listar todas as listas de um quadro
- ✅ Atualizar nome da lista
- ✅ Excluir lista (com confirmação)

### Cartões
- ✅ Criar cartão (título + descrição + data de vencimento)
- ✅ Listar todos os cartões de uma lista
- ✅ Atualizar cartão
- ✅ Excluir cartão (com confirmação)
- ✅ Mover cartão entre listas do mesmo quadro

### Extras
- ⏰ Indicador de prazo: atrasado, vence hoje, no prazo
- 🎨 Interface colorida com ANSI
- 🛡️ Validação de entradas e mensagens de erro claras

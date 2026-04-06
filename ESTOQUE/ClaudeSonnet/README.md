# 📦 Sistema de Controle de Estoque Multi-Armazéns

Sistema completo de gerenciamento de estoque com suporte a múltiplos armazéns, desenvolvido em Java puro para terminal.

---

## ▶ Como Executar

### Linux / macOS
```bash
chmod +x executar.sh
./executar.sh
```

### Windows
```
executar.bat
```

### Direto com Java
```bash
java -Dfile.encoding=UTF-8 -jar EstoqueMultiArmazem.jar
```

**Requisito:** Java 11 ou superior instalado.

---

## 🏗 Estrutura do Projeto

```
src/
└── main/java/estoque/
    ├── Main.java                        ← Ponto de entrada
    ├── model/
    │   ├── Armazem.java                 ← Entidade Armazém
    │   ├── Produto.java                 ← Entidade Produto
    │   └── Movimentacao.java            ← Entidade Movimentação
    ├── repository/
    │   ├── ArmazemRepository.java       ← CRUD de Armazéns
    │   ├── ProdutoRepository.java       ← CRUD de Produtos
    │   └── MovimentacaoRepository.java  ← Registro de movimentações
    ├── service/
    │   └── EstoqueService.java          ← Regras de negócio
    ├── ui/
    │   ├── ArmazemUI.java               ← Menus de Armazém
    │   ├── ProdutoUI.java               ← Menus de Produto
    │   └── MovimentacaoUI.java          ← Menus de Movimentação
    └── util/
        ├── Console.java                 ← Cores ANSI e formatação
        └── Leitor.java                  ← Leitura segura de entradas
```

---

## ✅ Funcionalidades

### 🏭 Armazéns
| Operação         | Descrição                                              |
|------------------|--------------------------------------------------------|
| Criar            | Cadastra novo armazém com nome e localização           |
| Visualizar todos | Lista todos os armazéns com total de itens em estoque  |
| Ver estoque      | Exibe todos os produtos e quantidades de um armazém    |
| Atualizar        | Altera nome e/ou localização de um armazém             |
| Excluir          | Remove armazém (só se não houver estoque)              |

### 📦 Produtos
| Operação   | Descrição                                                     |
|------------|---------------------------------------------------------------|
| Registrar  | Cadastra produto com nome, descrição e preço                  |
| Listar     | Exibe todos os produtos com estoque global em tempo real      |
| Detalhar   | Mostra informações completas de um produto                    |
| Atualizar  | Altera nome, descrição e/ou preço                             |
| Excluir    | Remove produto (só se não houver estoque em nenhum armazém)   |

### 🔄 Movimentações
| Operação         | Descrição                                              |
|------------------|--------------------------------------------------------|
| Entrada          | Registra recebimento de produtos em um armazém         |
| Saída            | Registra retirada de produtos de um armazém            |
| Transferência    | Move produtos entre dois armazéns distintos            |
| Histórico geral  | Lista todas as movimentações com data/hora             |
| Por armazém      | Filtra movimentações de um armazém específico          |
| Por produto      | Filtra movimentações de um produto específico          |

---

## 🛡 Regras de Negócio

- **Excluir armazém**: bloqueado se houver produtos em estoque
- **Excluir produto**: bloqueado se houver estoque em qualquer armazém
- **Saída/Transferência**: bloqueadas se quantidade solicitada > disponível
- **Transferência**: origem e destino não podem ser o mesmo armazém
- **Alerta visual**: estoque < 5 unidades exibido em vermelho/amarelo

---

## 💡 Compilar do zero

```bash
mkdir out
javac -d out -encoding UTF-8 $(find src -name "*.java")
jar cfe EstoqueMultiArmazem.jar estoque.Main -C out .
```

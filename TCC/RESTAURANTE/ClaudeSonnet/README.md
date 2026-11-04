# 🍴 Sistema de Pedidos para Restaurante

Sistema completo de gerenciamento de pedidos via terminal, desenvolvido em Java puro.

## ✅ Funcionalidades

| Módulo | Recursos |
|--------|----------|
| **Cardápio** | Cadastrar, editar, remover alimentos e preços; ativar/desativar disponibilidade |
| **Pedidos** | Criar, visualizar, editar itens, atualizar status |
| **Cozinha** | Receber pedidos, iniciar preparo, marcar como pronto, enviar mensagens |
| **Pagamento** | Dinheiro, Cartão de Crédito/Débito, PIX; cálculo de troco |
| **Recibo** | Geração detalhada com histórico completo |
| **Dashboard** | Visão em tempo real de pedidos ativos, na cozinha e faturamento |

## 🚀 Como Executar

**Pré-requisito:** Java 11 ou superior instalado.

### Linux / macOS
```bash
chmod +x iniciar.sh
./iniciar.sh
```

### Windows
```
iniciar.bat
```

### Direto (qualquer SO)
```bash
java -jar restaurante.jar
```

## 🗂️ Estrutura do Projeto

```
restaurante/
├── restaurante.jar          ← Executável principal
├── iniciar.sh               ← Script Linux/macOS
├── iniciar.bat              ← Script Windows
├── README.md
└── src/
    └── main/java/restaurante/
        ├── App.java                        ← Ponto de entrada
        ├── model/
        │   ├── Alimento.java               ← Entidade de alimento
        │   ├── ItemPedido.java             ← Item dentro de um pedido
        │   ├── Pedido.java                 ← Entidade de pedido (com histórico)
        │   ├── StatusPedido.java           ← Enum de status
        │   └── FormaPagamento.java         ← Enum de formas de pagamento
        ├── repository/
        │   ├── AlimentoRepository.java     ← Armazenamento de alimentos
        │   └── PedidoRepository.java       ← Armazenamento de pedidos
        ├── service/
        │   ├── AlimentoService.java        ← Regras de negócio do cardápio
        │   ├── PedidoService.java          ← Regras de negócio dos pedidos
        │   └── CozinhaService.java         ← Integração com a cozinha
        ├── ui/
        │   └── MenuPrincipal.java          ← Interface de menus
        └── util/
            ├── ConsoleUI.java              ← Helpers de UI (cores, formatação)
            └── ReciboGenerator.java        ← Gerador de recibos
```

## 🔄 Fluxo de um Pedido

```
CRIADO → CONFIRMADO → ENVIADO À COZINHA → EM PREPARO → PRONTO → ENTREGUE → PAGO
                                                                    ↓
                                                               CANCELADO
```

## 🧾 Fluxo Típico de Uso

1. **Cardápio** → Cadastre os alimentos com preços
2. **Novo Pedido** → Informe cliente e mesa
3. **Adicionar Itens** → Escolha do cardápio com quantidade e observações
4. **Enviar para Cozinha** → O pedido vai para o painel da cozinha
5. **Painel da Cozinha** → Cozinha inicia preparo e marca como pronto
6. **Processar Pagamento** → Escolhe forma, calcula troco se dinheiro
7. **Gerar Recibo** → Exibe recibo completo com histórico

## 💡 Dicas

- Use o **ID** ou o **Número** do pedido (ex: `#0001`) para acessá-lo
- O sistema inicia com **15 alimentos** pré-cadastrados como exemplo
- O histórico registra cada ação com data/hora precisas
- O **Dashboard** na tela inicial atualiza em tempo real

## 📦 Recompilar (se modificar o código-fonte)

```bash
mkdir -p out
find src -name "*.java" | xargs javac -d out
jar cfe restaurante.jar restaurante.App -C out .
```

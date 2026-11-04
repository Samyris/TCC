# Rascunho da Seção de Resultados - Métricas CK

Documento gerado automaticamente a partir das três execuções dos
experimentos com as IAGs (8 sistemas × 7 IAGs × 3 execuções).
Cada subseção apresenta um **texto corrido** em estilo acadêmico
e uma lista de **bullets de conferência**.

Edite/adapte o conteúdo conforme necessário antes de incluir no TCC.

---

## Análise por Categoria de Métricas CK

### Métricas de Acoplamento

As métricas de acoplamento mensuram o grau de dependência entre as classes do sistema. Baixo acoplamento é desejável pois favorece a manutenção, a evolução e a reutilização dos módulos.

Os resultados obtidos para esta categoria, considerando-se a média das três
execuções e dos oito sistemas avaliados, apresentaram um cenário predominantemente positivo,
com 86.8% das classificações na faixa "Bom" entre as IAGs avaliadas.
A ferramenta **GitHubCopilot** destacou-se positivamente, atingindo
92.7% de avaliações "Bom" na categoria, enquanto a
**ClaudeSonnet** obteve o resultado mais fraco, com 74.0% de
avaliações "Bom".

Em uma análise por métrica, **cbo** foi a mais consistentemente
bem avaliada (100.0% de "Bom" em média entre as IAGs,
sistemas e execuções), o que sugere que as ferramentas conseguem, de forma geral,
manter esse aspecto sob controle. Em contrapartida, a métrica **rfc**
apresentou o maior percentual médio na faixa "Ruim" (7.0%),
indicando um ponto recorrente de fragilidade dos códigos gerados nesta dimensão.

Sob a ótica da evolução temporal entre as três execuções, o nível médio da categoria manteve-se estável entre as três execuções (variação agregada de -1.0 p.p.).
Entre as IAGs, a **AWSCodeWhisperer** apresentou o maior ganho (+3.3 p.p.
em "Bom" entre E1 e E3), enquanto a **ClaudeSonnet** sofreu a maior queda
(-6.0 p.p.). Quanto à estabilidade ao longo do tempo, a ferramenta
**GitHubCopilot** apresentou o comportamento mais consistente nesta categoria
(desvio-padrão de 0.42 p.p. entre as execuções), enquanto a
**ClaudeSonnet** exibiu maior oscilação (desvio-padrão de 3.02 p.p.).

**Síntese dos achados (conferência rápida):**

- IAG com melhor desempenho médio: **GitHubCopilot** (92.7% Bom)
- IAG com pior desempenho médio: **ClaudeSonnet** (74.0% Bom)
- Ranking médio Bom% por IAG: GitHubCopilot (92.7%), ChatGpt (91.3%), Gemini (90.9%), GeminiPlus (90.2%), AWSCodeWhisperer (85.4%), DeepSeek (79.9%), ClaudeSonnet (74.0%)
- Métrica mais bem avaliada: **cbo** (100.0% Bom em média)
- Métrica com maior % Ruim: **rfc** (7.0% Ruim em média)
- Métrica com maior % Regular: **fanin** (22.3% Regular em média)
- IAG que mais melhorou (E3-E1): **AWSCodeWhisperer** (+3.3 p.p.)
- IAG que mais regrediu (E3-E1): **ClaudeSonnet** (-6.0 p.p.)
- IAG mais estável entre execuções: **GitHubCopilot** (σ = 0.42 p.p.)
- IAG menos estável entre execuções: **ClaudeSonnet** (σ = 3.02 p.p.)
- Tendência agregada E1 → E3: -1.0 p.p. em "Bom"

---

### Métricas de Coesão

A coesão mensura o grau em que os elementos internos de uma classe colaboram para uma única responsabilidade. Alta coesão favorece a clareza, a manutenibilidade e o reuso, enquanto baixa coesão indica classes com responsabilidades mal delimitadas.

Os resultados obtidos para esta categoria, considerando-se a média das três
execuções e dos oito sistemas avaliados, apresentaram um cenário limitado, com fragilidades recorrentes,
com 21.0% das classificações na faixa "Bom" entre as IAGs avaliadas.
A ferramenta **ChatGpt** destacou-se positivamente, atingindo
24.3% de avaliações "Bom" na categoria, enquanto a
**DeepSeek** obteve o resultado mais fraco, com 14.7% de
avaliações "Bom".

Em uma análise por métrica, **lcom** foi a mais consistentemente
bem avaliada (63.0% de "Bom" em média entre as IAGs,
sistemas e execuções), o que sugere que as ferramentas conseguem, de forma geral,
manter esse aspecto sob controle. Em contrapartida, a métrica **lcc**
apresentou o maior percentual médio na faixa "Ruim" (100.0%),
indicando um ponto recorrente de fragilidade dos códigos gerados nesta dimensão.

Sob a ótica da evolução temporal entre as três execuções, o nível médio da categoria manteve-se estável entre as três execuções (variação agregada de +0.3 p.p.).
Entre as IAGs, a **AWSCodeWhisperer** apresentou o maior ganho (+3.5 p.p.
em "Bom" entre E1 e E3), enquanto a **ClaudeSonnet** sofreu a maior queda
(-6.2 p.p.). Quanto à estabilidade ao longo do tempo, a ferramenta
**GitHubCopilot** apresentou o comportamento mais consistente nesta categoria
(desvio-padrão de 1.15 p.p. entre as execuções), enquanto a
**ChatGpt** exibiu maior oscilação (desvio-padrão de 3.65 p.p.).

**Síntese dos achados (conferência rápida):**

- IAG com melhor desempenho médio: **ChatGpt** (24.3% Bom)
- IAG com pior desempenho médio: **DeepSeek** (14.7% Bom)
- Ranking médio Bom% por IAG: ChatGpt (24.3%), GitHubCopilot (23.8%), GeminiPlus (22.5%), Gemini (22.1%), AWSCodeWhisperer (19.8%), ClaudeSonnet (19.4%), DeepSeek (14.7%)
- Métrica mais bem avaliada: **lcom** (63.0% Bom em média)
- Métrica com maior % Ruim: **lcc** (100.0% Ruim em média)
- Métrica com maior % Regular: **lcc** (0.0% Regular em média)
- IAG que mais melhorou (E3-E1): **AWSCodeWhisperer** (+3.5 p.p.)
- IAG que mais regrediu (E3-E1): **ClaudeSonnet** (-6.2 p.p.)
- IAG mais estável entre execuções: **GitHubCopilot** (σ = 1.15 p.p.)
- IAG menos estável entre execuções: **ChatGpt** (σ = 3.65 p.p.)
- Tendência agregada E1 → E3: +0.3 p.p. em "Bom"

---

### Métricas de Herança

As métricas de herança avaliam a profundidade e a forma como as hierarquias entre classes são construídas. Hierarquias rasas e bem delimitadas tendem a indicar uso adequado da herança, evitando complexidade desnecessária.

Os resultados obtidos para esta categoria, considerando-se a média das três
execuções e dos oito sistemas avaliados, apresentaram um cenário predominantemente positivo,
com 99.8% das classificações na faixa "Bom" entre as IAGs avaliadas.
A ferramenta **AWSCodeWhisperer** destacou-se positivamente, atingindo
100.0% de avaliações "Bom" na categoria, enquanto a
**GeminiPlus** obteve o resultado mais fraco, com 98.2% de
avaliações "Bom".

Em uma análise por métrica, **noc** foi a mais consistentemente
bem avaliada (100.0% de "Bom" em média entre as IAGs,
sistemas e execuções), o que sugere que as ferramentas conseguem, de forma geral,
manter esse aspecto sob controle. Em contrapartida, a métrica **dit**
apresentou o maior percentual médio na faixa "Ruim" (0.5%),
indicando um ponto recorrente de fragilidade dos códigos gerados nesta dimensão.

Sob a ótica da evolução temporal entre as três execuções, o nível médio da categoria manteve-se estável entre as três execuções (variação agregada de -0.3 p.p.).
Entre as IAGs, a **AWSCodeWhisperer** apresentou o maior ganho (+0.0 p.p.
em "Bom" entre E1 e E3), enquanto a **GeminiPlus** sofreu a maior queda
(-2.4 p.p.). Quanto à estabilidade ao longo do tempo, a ferramenta
**AWSCodeWhisperer** apresentou o comportamento mais consistente nesta categoria
(desvio-padrão de 0.00 p.p. entre as execuções), enquanto a
**GeminiPlus** exibiu maior oscilação (desvio-padrão de 1.47 p.p.).

**Síntese dos achados (conferência rápida):**

- IAG com melhor desempenho médio: **AWSCodeWhisperer** (100.0% Bom)
- IAG com pior desempenho médio: **GeminiPlus** (98.2% Bom)
- Ranking médio Bom% por IAG: AWSCodeWhisperer (100.0%), ChatGpt (100.0%), ClaudeSonnet (100.0%), DeepSeek (100.0%), Gemini (100.0%), GitHubCopilot (100.0%), GeminiPlus (98.2%)
- Métrica mais bem avaliada: **noc** (100.0% Bom em média)
- Métrica com maior % Ruim: **dit** (0.5% Ruim em média)
- Métrica com maior % Regular: **dit** (0.0% Regular em média)
- IAG que mais melhorou (E3-E1): **AWSCodeWhisperer** (+0.0 p.p.)
- IAG que mais regrediu (E3-E1): **GeminiPlus** (-2.4 p.p.)
- IAG mais estável entre execuções: **AWSCodeWhisperer** (σ = 0.00 p.p.)
- IAG menos estável entre execuções: **GeminiPlus** (σ = 1.47 p.p.)
- Tendência agregada E1 → E3: -0.3 p.p. em "Bom"

---

### Métricas de Ocultação de Informações

As métricas de ocultação de informações refletem o grau de encapsulamento aplicado aos atributos e métodos das classes. Maior uso de membros privados sugere bom encapsulamento, reduzindo a exposição desnecessária de detalhes internos.

Os resultados obtidos para esta categoria, considerando-se a média das três
execuções e dos oito sistemas avaliados, apresentaram um cenário predominantemente positivo,
com 89.3% das classificações na faixa "Bom" entre as IAGs avaliadas.
A ferramenta **GitHubCopilot** destacou-se positivamente, atingindo
92.6% de avaliações "Bom" na categoria, enquanto a
**DeepSeek** obteve o resultado mais fraco, com 83.8% de
avaliações "Bom".

Em uma análise por métrica, **protectedMethodsQty** foi a mais consistentemente
bem avaliada (100.0% de "Bom" em média entre as IAGs,
sistemas e execuções), o que sugere que as ferramentas conseguem, de forma geral,
manter esse aspecto sob controle. Em contrapartida, a métrica **privateFieldsQty**
apresentou o maior percentual médio na faixa "Ruim" (10.6%),
indicando um ponto recorrente de fragilidade dos códigos gerados nesta dimensão.

Sob a ótica da evolução temporal entre as três execuções, o nível médio da categoria manteve-se estável entre as três execuções (variação agregada de +0.1 p.p.).
Entre as IAGs, a **Gemini** apresentou o maior ganho (+1.5 p.p.
em "Bom" entre E1 e E3), enquanto a **ClaudeSonnet** sofreu a maior queda
(-2.1 p.p.). Quanto à estabilidade ao longo do tempo, a ferramenta
**GitHubCopilot** apresentou o comportamento mais consistente nesta categoria
(desvio-padrão de 0.17 p.p. entre as execuções), enquanto a
**ClaudeSonnet** exibiu maior oscilação (desvio-padrão de 1.43 p.p.).

**Síntese dos achados (conferência rápida):**

- IAG com melhor desempenho médio: **GitHubCopilot** (92.6% Bom)
- IAG com pior desempenho médio: **DeepSeek** (83.8% Bom)
- Ranking médio Bom% por IAG: GitHubCopilot (92.6%), GeminiPlus (91.8%), ChatGpt (91.6%), Gemini (89.9%), AWSCodeWhisperer (89.1%), ClaudeSonnet (85.4%), DeepSeek (83.8%)
- Métrica mais bem avaliada: **protectedMethodsQty** (100.0% Bom em média)
- Métrica com maior % Ruim: **privateFieldsQty** (10.6% Ruim em média)
- Métrica com maior % Regular: **privateFieldsQty** (40.1% Regular em média)
- IAG que mais melhorou (E3-E1): **Gemini** (+1.5 p.p.)
- IAG que mais regrediu (E3-E1): **ClaudeSonnet** (-2.1 p.p.)
- IAG mais estável entre execuções: **GitHubCopilot** (σ = 0.17 p.p.)
- IAG menos estável entre execuções: **ClaudeSonnet** (σ = 1.43 p.p.)
- Tendência agregada E1 → E3: +0.1 p.p. em "Bom"

---

### Métricas de Tamanho e Complexidade - Parte 1

Esta primeira parte das métricas de tamanho concentra-se em indicadores estruturais amplos da classe (WMC, LOC) e na contagem de métodos por modificador de acesso e natureza.

Os resultados obtidos para esta categoria, considerando-se a média das três
execuções e dos oito sistemas avaliados, apresentaram um cenário satisfatório, mas com pontos de atenção,
com 74.4% das classificações na faixa "Bom" entre as IAGs avaliadas.
A ferramenta **GitHubCopilot** destacou-se positivamente, atingindo
84.3% de avaliações "Bom" na categoria, enquanto a
**ClaudeSonnet** obteve o resultado mais fraco, com 60.7% de
avaliações "Bom".

Em uma análise por métrica, **finalMethodsQty** foi a mais consistentemente
bem avaliada (100.0% de "Bom" em média entre as IAGs,
sistemas e execuções), o que sugere que as ferramentas conseguem, de forma geral,
manter esse aspecto sob controle. Em contrapartida, a métrica **publicMethodsQty**
apresentou o maior percentual médio na faixa "Ruim" (12.6%),
indicando um ponto recorrente de fragilidade dos códigos gerados nesta dimensão.

Sob a ótica da evolução temporal entre as três execuções, o nível médio da categoria manteve-se estável entre as três execuções (variação agregada de -2.7 p.p.).
Entre as IAGs, a **GeminiPlus** apresentou o maior ganho (+4.4 p.p.
em "Bom" entre E1 e E3), enquanto a **ClaudeSonnet** sofreu a maior queda
(-6.2 p.p.). Quanto à estabilidade ao longo do tempo, a ferramenta
**DeepSeek** apresentou o comportamento mais consistente nesta categoria
(desvio-padrão de 0.13 p.p. entre as execuções), enquanto a
**ClaudeSonnet** exibiu maior oscilação (desvio-padrão de 3.12 p.p.).

**Síntese dos achados (conferência rápida):**

- IAG com melhor desempenho médio: **GitHubCopilot** (84.3% Bom)
- IAG com pior desempenho médio: **ClaudeSonnet** (60.7% Bom)
- Ranking médio Bom% por IAG: GitHubCopilot (84.3%), ChatGpt (82.6%), GeminiPlus (78.4%), Gemini (77.4%), AWSCodeWhisperer (71.8%), DeepSeek (62.5%), ClaudeSonnet (60.7%)
- Métrica mais bem avaliada: **finalMethodsQty** (100.0% Bom em média)
- Métrica com maior % Ruim: **publicMethodsQty** (12.6% Ruim em média)
- Métrica com maior % Regular: **publicMethodsQty** (42.7% Regular em média)
- IAG que mais melhorou (E3-E1): **GeminiPlus** (+4.4 p.p.)
- IAG que mais regrediu (E3-E1): **ClaudeSonnet** (-6.2 p.p.)
- IAG mais estável entre execuções: **DeepSeek** (σ = 0.13 p.p.)
- IAG menos estável entre execuções: **ClaudeSonnet** (σ = 3.12 p.p.)
- Tendência agregada E1 → E3: -2.7 p.p. em "Bom"

---

### Métricas de Tamanho e Complexidade - Parte 2

A segunda parte das métricas de tamanho aborda a quantidade de campos (atributos) por modificador, além de elementos estruturais como classes anônimas e classes internas.

Os resultados obtidos para esta categoria, considerando-se a média das três
execuções e dos oito sistemas avaliados, apresentaram um cenário predominantemente positivo,
com 93.5% das classificações na faixa "Bom" entre as IAGs avaliadas.
A ferramenta **GitHubCopilot** destacou-se positivamente, atingindo
95.9% de avaliações "Bom" na categoria, enquanto a
**ClaudeSonnet** obteve o resultado mais fraco, com 88.9% de
avaliações "Bom".

Em uma análise por métrica, **anonymousClassesQty** foi a mais consistentemente
bem avaliada (100.0% de "Bom" em média entre as IAGs,
sistemas e execuções), o que sugere que as ferramentas conseguem, de forma geral,
manter esse aspecto sob controle. Em contrapartida, a métrica **totalFieldsQty**
apresentou o maior percentual médio na faixa "Ruim" (9.3%),
indicando um ponto recorrente de fragilidade dos códigos gerados nesta dimensão.

Sob a ótica da evolução temporal entre as três execuções, o nível médio da categoria manteve-se estável entre as três execuções (variação agregada de +0.6 p.p.).
Entre as IAGs, a **ChatGpt** apresentou o maior ganho (+2.5 p.p.
em "Bom" entre E1 e E3), enquanto a **ClaudeSonnet** sofreu a maior queda
(-1.0 p.p.). Quanto à estabilidade ao longo do tempo, a ferramenta
**Gemini** apresentou o comportamento mais consistente nesta categoria
(desvio-padrão de 0.31 p.p. entre as execuções), enquanto a
**ClaudeSonnet** exibiu maior oscilação (desvio-padrão de 3.01 p.p.).

**Síntese dos achados (conferência rápida):**

- IAG com melhor desempenho médio: **GitHubCopilot** (95.9% Bom)
- IAG com pior desempenho médio: **ClaudeSonnet** (88.9% Bom)
- Ranking médio Bom% por IAG: GitHubCopilot (95.9%), ChatGpt (95.1%), GeminiPlus (95.0%), Gemini (94.7%), AWSCodeWhisperer (93.0%), DeepSeek (91.0%), ClaudeSonnet (88.9%)
- Métrica mais bem avaliada: **anonymousClassesQty** (100.0% Bom em média)
- Métrica com maior % Ruim: **totalFieldsQty** (9.3% Ruim em média)
- Métrica com maior % Regular: **totalFieldsQty** (28.7% Regular em média)
- IAG que mais melhorou (E3-E1): **ChatGpt** (+2.5 p.p.)
- IAG que mais regrediu (E3-E1): **ClaudeSonnet** (-1.0 p.p.)
- IAG mais estável entre execuções: **Gemini** (σ = 0.31 p.p.)
- IAG menos estável entre execuções: **ClaudeSonnet** (σ = 3.01 p.p.)
- Tendência agregada E1 → E3: +0.6 p.p. em "Bom"

---

### Métricas de Tamanho e Complexidade - Parte 3

A terceira parte das métricas de tamanho refere-se a elementos léxicos do corpo das classes, como contagem de números, atribuições, literais, variáveis e palavras únicas.

Os resultados obtidos para esta categoria, considerando-se a média das três
execuções e dos oito sistemas avaliados, apresentaram um cenário satisfatório, mas com pontos de atenção,
com 72.3% das classificações na faixa "Bom" entre as IAGs avaliadas.
A ferramenta **ChatGpt** destacou-se positivamente, atingindo
81.1% de avaliações "Bom" na categoria, enquanto a
**ClaudeSonnet** obteve o resultado mais fraco, com 58.9% de
avaliações "Bom".

Em uma análise por métrica, **logStatementsQty** foi a mais consistentemente
bem avaliada (100.0% de "Bom" em média entre as IAGs,
sistemas e execuções), o que sugere que as ferramentas conseguem, de forma geral,
manter esse aspecto sob controle. Em contrapartida, a métrica **stringLiteralsQty**
apresentou o maior percentual médio na faixa "Ruim" (20.4%),
indicando um ponto recorrente de fragilidade dos códigos gerados nesta dimensão.

Sob a ótica da evolução temporal entre as três execuções, o nível médio da categoria manteve-se estável entre as três execuções (variação agregada de -0.1 p.p.).
Entre as IAGs, a **GeminiPlus** apresentou o maior ganho (+6.3 p.p.
em "Bom" entre E1 e E3), enquanto a **Gemini** sofreu a maior queda
(-3.1 p.p.). Quanto à estabilidade ao longo do tempo, a ferramenta
**GitHubCopilot** apresentou o comportamento mais consistente nesta categoria
(desvio-padrão de 0.52 p.p. entre as execuções), enquanto a
**GeminiPlus** exibiu maior oscilação (desvio-padrão de 3.18 p.p.).

**Síntese dos achados (conferência rápida):**

- IAG com melhor desempenho médio: **ChatGpt** (81.1% Bom)
- IAG com pior desempenho médio: **ClaudeSonnet** (58.9% Bom)
- Ranking médio Bom% por IAG: ChatGpt (81.1%), GitHubCopilot (80.8%), Gemini (75.0%), GeminiPlus (73.2%), AWSCodeWhisperer (71.5%), DeepSeek (61.8%), ClaudeSonnet (58.9%)
- Métrica mais bem avaliada: **logStatementsQty** (100.0% Bom em média)
- Métrica com maior % Ruim: **stringLiteralsQty** (20.4% Ruim em média)
- Métrica com maior % Regular: **assignmentsQty** (41.4% Regular em média)
- IAG que mais melhorou (E3-E1): **GeminiPlus** (+6.3 p.p.)
- IAG que mais regrediu (E3-E1): **Gemini** (-3.1 p.p.)
- IAG mais estável entre execuções: **GitHubCopilot** (σ = 0.52 p.p.)
- IAG menos estável entre execuções: **GeminiPlus** (σ = 3.18 p.p.)
- Tendência agregada E1 → E3: -0.1 p.p. em "Bom"

---

### Métricas de Tamanho e Complexidade - Parte 4

A quarta parte das métricas de tamanho descreve a complexidade do fluxo de controle, com indicadores como quantidade de retornos, laços, comparações, blocos try/catch e profundidade de blocos aninhados.

Os resultados obtidos para esta categoria, considerando-se a média das três
execuções e dos oito sistemas avaliados, apresentaram um cenário predominantemente positivo,
com 84.1% das classificações na faixa "Bom" entre as IAGs avaliadas.
A ferramenta **GitHubCopilot** destacou-se positivamente, atingindo
92.1% de avaliações "Bom" na categoria, enquanto a
**ClaudeSonnet** obteve o resultado mais fraco, com 71.5% de
avaliações "Bom".

Em uma análise por métrica, **parenthesizedExpsQty** foi a mais consistentemente
bem avaliada (98.9% de "Bom" em média entre as IAGs,
sistemas e execuções), o que sugere que as ferramentas conseguem, de forma geral,
manter esse aspecto sob controle. Em contrapartida, a métrica **returnQty**
apresentou o maior percentual médio na faixa "Ruim" (8.9%),
indicando um ponto recorrente de fragilidade dos códigos gerados nesta dimensão.

Sob a ótica da evolução temporal entre as três execuções, o nível médio da categoria manteve-se estável entre as três execuções (variação agregada de -1.1 p.p.).
Entre as IAGs, a **DeepSeek** apresentou o maior ganho (+3.4 p.p.
em "Bom" entre E1 e E3), enquanto a **ClaudeSonnet** sofreu a maior queda
(-3.8 p.p.). Quanto à estabilidade ao longo do tempo, a ferramenta
**ChatGpt** apresentou o comportamento mais consistente nesta categoria
(desvio-padrão de 0.23 p.p. entre as execuções), enquanto a
**GeminiPlus** exibiu maior oscilação (desvio-padrão de 2.49 p.p.).

**Síntese dos achados (conferência rápida):**

- IAG com melhor desempenho médio: **GitHubCopilot** (92.1% Bom)
- IAG com pior desempenho médio: **ClaudeSonnet** (71.5% Bom)
- Ranking médio Bom% por IAG: GitHubCopilot (92.1%), ChatGpt (89.8%), GeminiPlus (87.5%), Gemini (86.7%), AWSCodeWhisperer (83.0%), DeepSeek (75.2%), ClaudeSonnet (71.5%)
- Métrica mais bem avaliada: **parenthesizedExpsQty** (98.9% Bom em média)
- Métrica com maior % Ruim: **returnQty** (8.9% Ruim em média)
- Métrica com maior % Regular: **returnQty** (42.9% Regular em média)
- IAG que mais melhorou (E3-E1): **DeepSeek** (+3.4 p.p.)
- IAG que mais regrediu (E3-E1): **ClaudeSonnet** (-3.8 p.p.)
- IAG mais estável entre execuções: **ChatGpt** (σ = 0.23 p.p.)
- IAG menos estável entre execuções: **GeminiPlus** (σ = 2.49 p.p.)
- Tendência agregada E1 → E3: -1.1 p.p. em "Bom"

---

## Confiabilidade e Qualidade Estrutural

A análise estrutural apresentada nas seções anteriores considera todas as
combinações IAG × Sistema × Execução em que houve geração de código compilável,
incluindo casos em que o software cumpriu apenas parcialmente os requisitos
especificados (por exemplo, exibindo dados mocados em vez de implementar a
persistência). Para uma comparação metodologicamente justa entre as ferramentas,
é necessário **separar duas dimensões distintas de desempenho**: (i) a *qualidade
estrutural condicional*, ou seja, quão boas são as métricas CK quando o código
existe e compila; e (ii) a *completude funcional*, definida como a proporção
de tentativas em que a ferramenta cumpriu *plenamente* os requisitos do sistema
solicitado (status "Sim" da análise qualitativa).

É importante destacar uma limitação metodológica intrínseca às métricas CK
nesse contexto: por mensurarem características estruturais (linhas de código,
complexidade ciclomática, número de atributos, acoplamento), elas não distinguem
entre uma implementação completa e funcional e um *stub* que apenas compila e
retorna dados predefinidos. Em consequência, uma IAG que produz código simples
mas incompleto pode obter resultados artificialmente melhores nas métricas CK
do que uma IAG que produz implementações completas, porém estruturalmente mais
complexas.

A Tabela abaixo reporta, para cada IAG: o número de tentativas com funcionamento
pleno (Sim), com funcionamento parcial, a taxa de completude funcional, a
qualidade estrutural condicional (Bom% sobre todas as tentativas compiláveis)
e a qualidade efetiva completa, definida como `Bom% condicional × taxa de
completude`. Esta última penaliza ferramentas que produzem código incompleto,
oferecendo o critério mais conservador e adequado para conclusões de mérito
final entre as ferramentas.

| IAG | Funcionou Pleno (Sim) | Funcionou Parcial | Taxa de Completude | Bom% condicional | Bom% efetivo completo |
| --- | --- | --- | --- | --- | --- |
| AWSCodeWhisperer | 23/24 | 1/24 | 95.8% | 78.3% | 75.0% |
| DeepSeek | 22/24 | 1/24 | 91.7% | 71.8% | 65.8% |
| Gemini | 16/24 | 7/24 | 66.7% | 81.5% | 54.3% |
| ChatGpt | 15/24 | 9/24 | 62.5% | 84.4% | 52.8% |
| ClaudeSonnet | 17/24 | 0/24 | 70.8% | 70.0% | 49.6% |
| GeminiPlus | 10/24 | 10/24 | 41.7% | 81.7% | 34.0% |
| GitHubCopilot | 9/24 | 14/24 | 37.5% | 85.4% | 32.0% |

Sob o critério da qualidade efetiva completa, a ferramenta **AWSCodeWhisperer**
apresentou o melhor desempenho global (75.0%
de Bom efetivo completo, com taxa de completude de 95.8%),
enquanto a **GitHubCopilot** obteve o pior resultado
(32.0% de Bom efetivo completo, taxa de
completude de 37.5%). Em termos exclusivos de
funcionalidade completa, **AWSCodeWhisperer** foi a mais bem-sucedida
em atender plenamente os requisitos (95.8%
das tentativas) e **GitHubCopilot** a menos bem-sucedida
(37.5%).

Destaca-se especialmente o caso da ferramenta **GitHubCopilot**, cuja qualidade condicional (85.4%) parece atrativa, mas, quando ponderada pela taxa de completude funcional (37.5%), recua para 32.0% de Bom efetivo completo. Esse tipo de discrepância evidencia uma limitação relevante da análise baseada exclusivamente em métricas CK: códigos parcialmente funcionais — como aqueles que retornam dados mocados em vez de implementar a lógica completa — frequentemente apresentam estrutura mais simples (menor LOC, WMC e número de atributos), o que pode mascarar uma qualidade estrutural aparentemente superior sobre código que, na prática, não cumpre os requisitos funcionais especificados.

**Síntese dos achados (conferência rápida):**

- IAG com melhor qualidade efetiva completa: **AWSCodeWhisperer** (75.0%)
- IAG com pior qualidade efetiva completa: **GitHubCopilot** (32.0%)
- IAG com maior taxa de completude funcional: **AWSCodeWhisperer** (95.8%)
- IAG com menor taxa de completude funcional: **GitHubCopilot** (37.5%)
- Combinações IAG/Sistema excluídas (NAO_FUNCIONOU): 14

---

## Síntese Geral dos Resultados

Considerando-se o conjunto das oito categorias de métricas CK, dos oito sistemas
avaliados e da média das três execuções do experimento, a ferramenta
**GitHubCopilot** apresentou o melhor resultado agregado, com 85.4%
das métricas classificadas como "Bom". Em contrapartida, a **ClaudeSonnet** obteve
o pior resultado agregado (70.0% Bom).

A análise por categoria revelou que a dimensão **Heranca** foi aquela em que
as IAGs apresentaram, em média, o melhor desempenho (99.8%
de "Bom"), enquanto a categoria **Coesao** concentrou as maiores fragilidades
(21.0% de "Bom"), constituindo o principal ponto de atenção
do estudo.

Sob a perspectiva temporal, a evolução entre a primeira e a terceira execução
foi heterogênea entre as ferramentas: a **GeminiPlus** apresentou o
maior aprimoramento (+1.4 p.p. em "Bom"), enquanto a
**ClaudeSonnet** regrediu (-3.4 p.p.). Tal heterogeneidade
reforça a constatação de que o distanciamento temporal não garante,
isoladamente, melhoria automática da qualidade estrutural do código gerado.

**Nota metodológica.** Foram excluídas das médias as seguintes combinações em que a IAG não gerou código compilável/funcional para o respectivo sistema: ClaudeSonnet/ESTOQUE (E1), GeminiPlus/ESTOQUE (E1), ClaudeSonnet/GERENCIADORPROJETOS (E1), GeminiPlus/GERENCIADORPROJETOS (E1), ClaudeSonnet/RESTAURANTE (E1), GitHubCopilot/BIBLIOTECA (E1), ClaudeSonnet/FINANCAS (E1), ClaudeSonnet/ESTOQUE (E2), GeminiPlus/GERENCIADORPROJETOS (E2), ClaudeSonnet/RESTAURANTE (E2), ClaudeSonnet/FINANCAS (E2), Gemini/GERENCIADORPROJETOS (E3), DeepSeek/RESTAURANTE (E3), GeminiPlus/FINANCAS (E3). Para essas combinações, não havia código a ser avaliado pelas métricas estruturais, motivo pelo qual o caso foi tratado como dado faltante em vez de ser computado como `0% Bom`.

**Síntese dos achados (conferência rápida):**

- Ranking agregado (% Bom médio): GitHubCopilot (85.4%), ChatGpt (84.4%), GeminiPlus (81.7%), Gemini (81.5%), AWSCodeWhisperer (78.3%), DeepSeek (71.8%), ClaudeSonnet (70.0%)
- Categoria mais bem avaliada: **Heranca** (99.8% Bom)
- Categoria mais crítica: **Coesao** (21.0% Bom)
- IAG que mais evoluiu E1 → E3: **GeminiPlus** (+1.4 p.p.)
- IAG que mais regrediu E1 → E3: **ClaudeSonnet** (-3.4 p.p.)
- Combinações IAG/Sistema excluídas (NAO_FUNCIONOU): 14

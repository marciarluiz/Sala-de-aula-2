# Atividade 12 — Controle de Estoque

## Enunciado resumido

Criar uma classe `Produto` com nome, preço e quantidade, com os métodos adicionar estoque, retirar estoque (nunca deixando a quantidade negativa) e mostrar o estoque. As classes de apoio são `Estoque` (agrupa os produtos) e `MovimentacaoEstoque` (registra uma entrada ou saída).

## Classes

- `Produto` — nome, preco, quantidade; `adicionarEstoque(int)`, `retirarEstoque(int)` (devolve `false` e não altera nada se a retirada for maior que o estoque), `mostrarEstoque()`.
- `Estoque` — nome, lista de produtos; `adicionarProduto()`, `buscarProduto()`, `mostrarEstoque()`.
- `MovimentacaoEstoque` — tipo ("entrada"/"saida"), produto, quantidade, data; `registrar()`, `mostrarMovimentacao()`.
- `Main` — 2 produtos (Camiseta, 10 unidades; Calca jeans, 5 unidades), com entrada de 5 camisetas, saída de 2 calças e uma tentativa de retirar 10 calças (mais que o estoque).

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
=== Controle de Estoque ===
Estoque: Loja Central
Produto: Camiseta - preco R$ 49.9 - quantidade em estoque: 10
Produto: Calca jeans - preco R$ 129.9 - quantidade em estoque: 5
--- Movimentacoes ---
Movimentacao: entrada - Camiseta - 5 unidades - 08/12/2026
5 unidades de Camiseta adicionadas. Estoque atual: 15.
Movimentacao: saida - Calca jeans - 2 unidades - 08/12/2026
2 unidades de Calca jeans retiradas. Estoque atual: 3.
--- Tentativa de retirar mais que o estoque ---
Movimentacao: saida - Calca jeans - 10 unidades - 08/12/2026
Estoque insuficiente de Calca jeans: tentativa de retirar 10, disponivel 3.
--- Estoque final ---
Estoque: Loja Central
Produto: Camiseta - preco R$ 49.9 - quantidade em estoque: 15
Produto: Calca jeans - preco R$ 129.9 - quantidade em estoque: 3
```

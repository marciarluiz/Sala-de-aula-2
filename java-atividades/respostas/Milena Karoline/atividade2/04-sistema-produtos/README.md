# Atividade 04 — Sistema de Produtos

## Enunciado resumido

Superclasse `Produto` com nome e preço. Subclasses `ProdutoEletronico` (com garantia em meses, desconto de 10%) e `ProdutoAlimenticio` (com data de validade, desconto de 5%). O método `calcularDesconto()` é sobrescrito em cada subclasse e `exibirProduto()` mostra preço original, desconto e preço final. O `Main` cria 2 produtos eletrônicos e 2 alimentícios.

## Classes

- `Produto.java` — superclasse: nome e preço; desconto base zero e exibe o produto.
- `ProdutoEletronico.java` — subclasse de Produto: garantia em meses; desconto de 10%.
- `ProdutoAlimenticio.java` — subclasse de Produto: data de validade; desconto de 5%.
- `Main.java` — cria os objetos com valores fixos e demonstra o comportamento das classes.

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
--- Produto Eletrônico ---
Nome: Notebook
Garantia: 12 meses
Preço original: R$ 3000.0
Desconto: R$ 300.0
Preço final: R$ 2700.0

--- Produto Eletrônico ---
Nome: Smartphone
Garantia: 24 meses
Preço original: R$ 2000.0
Desconto: R$ 200.0
Preço final: R$ 1800.0

--- Produto Alimentício ---
Nome: Arroz
Data de validade: 31/12/2026
Preço original: R$ 25.0
Desconto: R$ 1.25
Preço final: R$ 23.75

--- Produto Alimentício ---
Nome: Chocolate
Data de validade: 15/06/2026
Preço original: R$ 10.0
Desconto: R$ 0.5
Preço final: R$ 9.5
```

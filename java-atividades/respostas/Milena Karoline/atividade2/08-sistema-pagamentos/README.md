# Atividade 08 — Sistema de Pagamentos

## Enunciado resumido

Superclasse `Pagamento` com valor. Subclasses `PagamentoPix` (com chave Pix, que processa com "Pagamento via Pix realizado") e `PagamentoCartao` (com número de parcelas, que processa com "Pagamento via cartão realizado"). O método `processarPagamento()` é sobrescrito em cada subclasse e `exibirComprovante()` mostra o comprovante. O `Main` cria 1 pagamento via Pix e 1 via cartão.

## Classes

- `Pagamento.java` — superclasse: valor; processa o pagamento e exibe o comprovante.
- `PagamentoPix.java` — subclasse de Pagamento: chave Pix; processa com "Pagamento via Pix realizado".
- `PagamentoCartao.java` — subclasse de Pagamento: número de parcelas; processa com "Pagamento via cartão realizado".
- `Main.java` — cria os objetos com valores fixos e demonstra o comportamento das classes.

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
Pagamento via Pix realizado no valor de R$ 150.0.
--- Comprovante Pix ---
Valor: R$ 150.0
Chave Pix: milena@email.com

Pagamento via cartão realizado no valor de R$ 600.0 em 3 parcelas.
--- Comprovante Cartão ---
Valor: R$ 600.0
Parcelas: 3
Valor por parcela: R$ 200.0
```

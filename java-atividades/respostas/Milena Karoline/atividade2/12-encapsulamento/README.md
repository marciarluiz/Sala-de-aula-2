# Atividade 12 — Encapsulamento

**Resposta correta: c** — Encapsulamento.

## Demonstração

`ContaBancaria` guarda o `saldo` como `private`. O saldo só pode ser alterado
pelos métodos `depositar()` e `sacar()`, que validam os valores. `Cliente`
possui uma conta e `Transacao` registra um depósito ou um saque nessa conta.

## Como compilar e executar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
Cliente: Milena - CPF: 111.222.333-44
Conta 1234 - Milena - Saldo: R$ 1000.0
Deposito de R$ 500.0 realizado.
Saque de R$ 150.0 realizado.
Conta 1234 - Milena - Saldo: R$ 1350.0
```

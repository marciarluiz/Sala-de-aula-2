# Atividade 05 — Sistema Bancário

## Enunciado resumido

Superclasse `ContaBancaria` com titular e saldo. Subclasses `ContaCorrente` (com taxa de saque: o saque desconta a taxa) e `ContaPoupanca` (com taxa de rendimento, saque sem taxa). Métodos `depositar`, `sacar` (sobrescrito) e `exibirSaldo`. O saldo nunca fica negativo e só valores positivos são aceitos. O `Main` cria 1 conta corrente e 1 conta poupança, com depósitos e saques.

## Classes

- `ContaBancaria.java` — superclasse: titular e saldo; deposita, saca e exibe o saldo (nunca negativo, só valores positivos).
- `ContaCorrente.java` — subclasse de ContaBancaria: taxa de saque; o saque desconta valor + taxa.
- `ContaPoupanca.java` — subclasse de ContaBancaria: taxa de rendimento; saque sem taxa; aplica o rendimento ao saldo.
- `Main.java` — cria os objetos com valores fixos e demonstra o comportamento das classes.

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
Saque de R$ 200.0 realizado (taxa de R$ 5.0).
--- Conta Corrente ---
Titular: João Silva
Saldo: R$ 1295.0

Saque não realizado: valor inválido ou saldo insuficiente.
--- Conta Corrente ---
Titular: João Silva
Saldo: R$ 1295.0

Saque de R$ 400.0 realizado (sem taxa).
Rendimento de 2.0% aplicado.
--- Conta Poupança ---
Titular: Maria Santos
Saldo: R$ 1938.0
```

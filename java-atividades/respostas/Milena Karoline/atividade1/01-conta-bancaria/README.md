# Atividade 01 - Conta Bancaria

## Enunciado resumido
Criar uma classe `ContaBancaria` com os atributos `titular`, `numeroConta` e `saldo`,
e os metodos `depositar`, `sacar` e `exibirSaldo`. Classes de apoio: `Cliente`
(dono da conta) e `Transacao` (registro de deposito/saque).

## Classes
- `ContaBancaria` - titular, numeroConta, saldo; depositar, sacar, exibirSaldo
- `Cliente` - nome, cpf, conta
- `Transacao` - tipo, valor, data, conta
- `Main` - cria a conta, deposita R$ 1000, saca R$ 500 e exibe o saldo final

## Como compilar e rodar
```bash
cd src
javac *.java
java Main
```

## Saida esperada
```
Nome: Milena Karoline dos Santos Souza
CPF: 000.000.000-00
Conta: 12345
Deposito de R$ 1000.0 realizado.
Transacao: Deposito - R$ 1000.0 - Data: 08/12/2026
Saque de R$ 500.0 realizado.
Transacao: Saque - R$ 500.0 - Data: 08/12/2026
Titular: Milena Karoline dos Santos Souza
Conta: 12345
Saldo atual: R$ 500.0
```

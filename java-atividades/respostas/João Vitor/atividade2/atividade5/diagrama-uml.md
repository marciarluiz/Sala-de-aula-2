# Diagrama UML de Classes — Atividade 5: Sistema Bancário

Autor: João Vitor Pereira Maciel. Diagrama em Mermaid; a versão em PlantUML está em `diagrama-uml.puml`.
Legenda de visibilidade: `+` público, `-` privado, `#` protegido.

```mermaid
classDiagram
    class ContaBancaria {
        -String titular
        -double saldo
        +ContaBancaria(String titular, double saldo)
        +getTitular() String
        +setTitular(String titular) void
        +getSaldo() double
        #setSaldo(double saldo) void
        +depositar(double valor) void
        +sacar(double valor) void
        +exibirSaldo() void
    }
    class ContaCorrente {
        -double taxaSaque
        +ContaCorrente(String titular, double saldo, double taxaSaque)
        +getTaxaSaque() double
        +setTaxaSaque(double taxaSaque) void
        +sacar(double valor) void
    }
    class ContaPoupanca {
        -double taxaRendimento
        +ContaPoupanca(String titular, double saldo, double taxaRendimento)
        +getTaxaRendimento() double
        +setTaxaRendimento(double taxaRendimento) void
        +sacar(double valor) void
        +exibirSaldo() void
    }
    ContaCorrente --|> ContaBancaria
    ContaPoupanca --|> ContaBancaria
```

Herança: ContaCorrente e ContaPoupanca estendem ContaBancaria (palavra-chave `extends`).

# Diagrama UML — Atividade 05 — Sistema Bancário

Diagrama de classes da atividade **Atividade 05 — Sistema Bancário**.

## Mermaid

```mermaid
classDiagram
    class ContaBancaria {
        -String titular
        -double saldo
        +ContaBancaria(String titular, double saldo)
        +getTitular() String
        +setTitular(String titular) void
        +getSaldo() double
        +setSaldo(double saldo) void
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
        +exibirSaldo() void
    }
    class ContaPoupanca {
        -double taxaRendimento
        +ContaPoupanca(String titular, double saldo, double taxaRendimento)
        +getTaxaRendimento() double
        +setTaxaRendimento(double taxaRendimento) void
        +aplicarRendimento() void
        +sacar(double valor) void
        +exibirSaldo() void
    }
    ContaCorrente --|> ContaBancaria
    ContaPoupanca --|> ContaBancaria
```

## PlantUML

```plantuml
@startuml
class ContaBancaria {
    - titular : String
    - saldo : double
    + ContaBancaria(String titular, double saldo)
    + getTitular() : String
    + setTitular(String titular) : void
    + getSaldo() : double
    + setSaldo(double saldo) : void
    + depositar(double valor) : void
    + sacar(double valor) : void
    + exibirSaldo() : void
}
class ContaCorrente {
    - taxaSaque : double
    + ContaCorrente(String titular, double saldo, double taxaSaque)
    + getTaxaSaque() : double
    + setTaxaSaque(double taxaSaque) : void
    + sacar(double valor) : void
    + exibirSaldo() : void
}
class ContaPoupanca {
    - taxaRendimento : double
    + ContaPoupanca(String titular, double saldo, double taxaRendimento)
    + getTaxaRendimento() : double
    + setTaxaRendimento(double taxaRendimento) : void
    + aplicarRendimento() : void
    + sacar(double valor) : void
    + exibirSaldo() : void
}
ContaBancaria <|-- ContaCorrente
ContaBancaria <|-- ContaPoupanca
@enduml
```

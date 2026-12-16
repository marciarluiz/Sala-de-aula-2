# Diagrama de classes — Atividade 5: Sistema Bancário

Representação em Mermaid do diagrama UML (o mesmo desenho está em PlantUML no arquivo `diagrama-uml.puml`).
Atributos privados levam o sinal `-` e os métodos públicos levam o sinal `+`.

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
    }
    class ContaPoupanca {
        -double taxaRendimento
        +ContaPoupanca(String titular, double saldo, double taxaRendimento)
        +getTaxaRendimento() double
        +setTaxaRendimento(double taxaRendimento) void
        +sacar(double valor) void
    }
    ContaCorrente --|> ContaBancaria
    ContaPoupanca --|> ContaBancaria
```

Herança: ContaCorrente estende ContaBancaria, ContaPoupanca estende ContaBancaria.

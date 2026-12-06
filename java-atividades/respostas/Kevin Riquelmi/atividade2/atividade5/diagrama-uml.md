# Diagrama UML — Atividade 5: Sistema Bancário

Diagrama de classes em Mermaid (pode ser aberto no diagrams.net / draw.io, no GitHub ou no Mermaid Live Editor). O mesmo diagrama está no arquivo `diagrama-uml.puml` em PlantUML.

```mermaid
classDiagram
    class ContaBancaria {
        -String titular
        -double saldo
        +ContaBancaria(String titular, double saldo)
        +depositar(double valor) void
        +sacar(double valor) void
        +exibirSaldo() void
    }
    class ContaCorrente {
        -double taxaSaque
        +ContaCorrente(String titular, double saldo, double taxaSaque)
        +sacar(double valor) void
    }
    class ContaPoupanca {
        -double taxaRendimento
        +ContaPoupanca(String titular, double saldo, double taxaRendimento)
        +sacar(double valor) void
    }
    ContaCorrente --|> ContaBancaria
    ContaPoupanca --|> ContaBancaria
```

Relacionamentos de herança: ContaCorrente, ContaPoupanca herdam de ContaBancaria (extends).
Atributos privados (-), métodos públicos (+).

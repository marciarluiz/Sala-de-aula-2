# Diagrama UML — Atividade 08 — Sistema de Pagamentos

Diagrama de classes da atividade **Atividade 08 — Sistema de Pagamentos**.

## Mermaid

```mermaid
classDiagram
    class Pagamento {
        -double valor
        +Pagamento(double valor)
        +getValor() double
        +setValor(double valor) void
        +processarPagamento() void
        +exibirComprovante() void
    }
    class PagamentoPix {
        -String chavePix
        +PagamentoPix(double valor, String chavePix)
        +getChavePix() String
        +setChavePix(String chavePix) void
        +processarPagamento() void
        +exibirComprovante() void
    }
    class PagamentoCartao {
        -int numeroParcelas
        +PagamentoCartao(double valor, int numeroParcelas)
        +getNumeroParcelas() int
        +setNumeroParcelas(int numeroParcelas) void
        +processarPagamento() void
        +exibirComprovante() void
    }
    PagamentoPix --|> Pagamento
    PagamentoCartao --|> Pagamento
```

## PlantUML

```plantuml
@startuml
class Pagamento {
    - valor : double
    + Pagamento(double valor)
    + getValor() : double
    + setValor(double valor) : void
    + processarPagamento() : void
    + exibirComprovante() : void
}
class PagamentoPix {
    - chavePix : String
    + PagamentoPix(double valor, String chavePix)
    + getChavePix() : String
    + setChavePix(String chavePix) : void
    + processarPagamento() : void
    + exibirComprovante() : void
}
class PagamentoCartao {
    - numeroParcelas : int
    + PagamentoCartao(double valor, int numeroParcelas)
    + getNumeroParcelas() : int
    + setNumeroParcelas(int numeroParcelas) : void
    + processarPagamento() : void
    + exibirComprovante() : void
}
Pagamento <|-- PagamentoPix
Pagamento <|-- PagamentoCartao
@enduml
```

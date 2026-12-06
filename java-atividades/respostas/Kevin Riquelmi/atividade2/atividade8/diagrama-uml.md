# Diagrama UML — Atividade 8: Sistema de Pagamentos

Diagrama de classes em Mermaid (pode ser aberto no diagrams.net / draw.io, no GitHub ou no Mermaid Live Editor). O mesmo diagrama está no arquivo `diagrama-uml.puml` em PlantUML.

```mermaid
classDiagram
    class Pagamento {
        -double valor
        +Pagamento(double valor)
        +processarPagamento() void
        +exibirComprovante() void
    }
    class PagamentoPix {
        -String chavePix
        +PagamentoPix(double valor, String chavePix)
        +processarPagamento() void
        +exibirComprovante() void
    }
    class PagamentoCartao {
        -int numeroParcelas
        +PagamentoCartao(double valor, int numeroParcelas)
        +processarPagamento() void
        +exibirComprovante() void
    }
    PagamentoPix --|> Pagamento
    PagamentoCartao --|> Pagamento
```

Relacionamentos de herança: PagamentoPix, PagamentoCartao herdam de Pagamento (extends).
Atributos privados (-), métodos públicos (+).

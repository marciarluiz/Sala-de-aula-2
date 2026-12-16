# Diagrama UML de Classes — Atividade 8: Sistema de Pagamentos

Autor: João Vitor Pereira Maciel. Diagrama em Mermaid; a versão em PlantUML está em `diagrama-uml.puml`.
Legenda de visibilidade: `+` público, `-` privado, `#` protegido.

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

Herança: PagamentoPix e PagamentoCartao estendem Pagamento (palavra-chave `extends`).

# Diagrama de classes — Atividade 8: Sistema de Pagamentos

Representação em Mermaid do diagrama UML (o mesmo desenho está em PlantUML no arquivo `diagrama-uml.puml`).
Atributos privados levam o sinal `-` e os métodos públicos levam o sinal `+`.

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

Herança: PagamentoPix estende Pagamento, PagamentoCartao estende Pagamento.

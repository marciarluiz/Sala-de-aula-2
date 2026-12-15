# UML — Sistema de Pagamentos

Diagrama de classes (renderizado automaticamente pelo GitHub; também pode ser colado em https://mermaid.live ou redesenhado no draw.io).

Legenda: `+` público · `-` privado · `#` protegido · seta com triângulo vazado = herança (`extends`)

```mermaid
classDiagram
class Pagamento {
  -valor : double
  +Pagamento(valor : double)
  +getValor() double
  +setValor(valor : double) void
  +processarPagamento() void
  +exibirComprovante() void
}
class PagamentoPix {
  -chavePix : String
  +PagamentoPix(valor : double, chavePix : String)
  +getChavePix() String
  +setChavePix(chavePix : String) void
  +processarPagamento() void
  +exibirComprovante() void
}
class PagamentoCartao {
  -numeroParcelas : int
  +PagamentoCartao(valor : double, numeroParcelas : int)
  +getNumeroParcelas() int
  +setNumeroParcelas(numeroParcelas : int) void
  +processarPagamento() void
  +exibirComprovante() void
}
Pagamento <|-- PagamentoPix
Pagamento <|-- PagamentoCartao
```

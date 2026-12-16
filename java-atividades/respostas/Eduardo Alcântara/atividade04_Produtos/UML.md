# UML — Sistema de Produtos

Diagrama de classes (renderizado automaticamente pelo GitHub; também pode ser colado em https://mermaid.live ou redesenhado no draw.io).

Legenda: `+` público · `-` privado · `#` protegido · seta com triângulo vazado = herança (`extends`)

```mermaid
classDiagram
class Produto {
  -nome : String
  -preco : double
  +Produto(nome : String, preco : double)
  +getNome() String
  +setNome(nome : String) void
  +getPreco() double
  +setPreco(preco : double) void
  +calcularDesconto() double
  +exibirProduto() void
}
class ProdutoEletronico {
  -garantiaMeses : int
  +ProdutoEletronico(nome : String, preco : double, garantiaMeses : int)
  +getGarantiaMeses() int
  +setGarantiaMeses(garantiaMeses : int) void
  +calcularDesconto() double
  +exibirProduto() void
}
class ProdutoAlimenticio {
  -dataValidade : String
  +ProdutoAlimenticio(nome : String, preco : double, dataValidade : String)
  +getDataValidade() String
  +setDataValidade(dataValidade : String) void
  +calcularDesconto() double
  +exibirProduto() void
}
Produto <|-- ProdutoEletronico
Produto <|-- ProdutoAlimenticio
```

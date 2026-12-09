# Diagrama UML - Sistema de Produtos

## Diagrama de classes (Mermaid)

```mermaid
classDiagram
class Produto {
  -String nome
  -double preco
  -int quantidade
  +Produto(String nome, double preco, int quantidade)
  +getNome() String
  +setNome(String nome) void
  +getPreco() double
  +setPreco(double preco) void
  +getQuantidade() int
  +setQuantidade(int quantidade) void
  +calcularValorEstoque() double
  +exibirProduto() void
  +aplicarDesconto(double percentual) void
}
class Categoria {
  -String nome
  -String descricao
  +Categoria(String nome, String descricao)
  +getNome() String
  +setNome(String nome) void
  +getDescricao() String
  +setDescricao(String descricao) void
  +exibirDados() void
}
class Estoque {
  -String codigo
  -String local
  -Produto produto
  +Estoque(String codigo, String local, Produto produto)
  +getCodigo() String
  +setCodigo(String codigo) void
  +getLocal() String
  +setLocal(String local) void
  +getProduto() Produto
  +setProduto(Produto produto) void
  +exibirEstoque() void
}
class Main {
  +main(String[] args) void
}
Produto "1" --> "1" Categoria : pertence a
Estoque "1" --> "1" Produto : controla
Main ..> Produto : usa
Main ..> Categoria : usa
Main ..> Estoque : usa
```

## Diagrama de classes (PlantUML)

```plantuml
@startuml
class Produto {
  - nome : String
  - preco : double
  - quantidade : int
  + Produto(nome : String, preco : double, quantidade : int)
  + getNome() : String
  + setNome(nome : String) : void
  + getPreco() : double
  + setPreco(preco : double) : void
  + getQuantidade() : int
  + setQuantidade(quantidade : int) : void
  + calcularValorEstoque() : double
  + exibirProduto() : void
  + aplicarDesconto(percentual : double) : void
}
class Categoria {
  - nome : String
  - descricao : String
  + Categoria(nome : String, descricao : String)
  + getNome() : String
  + setNome(nome : String) : void
  + getDescricao() : String
  + setDescricao(descricao : String) : void
  + exibirDados() : void
}
class Estoque {
  - codigo : String
  - local : String
  - produto : Produto
  + Estoque(codigo : String, local : String, produto : Produto)
  + getCodigo() : String
  + setCodigo(codigo : String) : void
  + getLocal() : String
  + setLocal(local : String) : void
  + getProduto() : Produto
  + setProduto(produto : Produto) : void
  + exibirEstoque() : void
}
class Main {
  + main(args : String[]) : void
}
Produto "1" --> "1" Categoria : pertence a
Estoque "1" --> "1" Produto : controla
Main ..> Produto : usa
Main ..> Categoria : usa
Main ..> Estoque : usa
@enduml
```

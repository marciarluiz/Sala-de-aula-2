# Atividade 12 — Controle de Estoque — Diagrama UML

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
        +adicionarEstoque(int quantidadeAdicionada) void
        +retirarEstoque(int quantidadeRetirada) boolean
        +mostrarEstoque() void
        +toString() String
    }
    class Estoque {
        -String nome
        -List~Produto~ produtos
        +Estoque(String nome)
        +getNome() String
        +setNome(String nome) void
        +getProdutos() List~Produto~
        +adicionarProduto(Produto produto) void
        +buscarProduto(String nomeProduto) Produto
        +mostrarEstoque() void
        +toString() String
    }
    class MovimentacaoEstoque {
        -String tipo
        -Produto produto
        -int quantidade
        -String data
        +MovimentacaoEstoque(String tipo, Produto produto, int quantidade, String data)
        +getTipo() String
        +setTipo(String tipo) void
        +getProduto() Produto
        +setProduto(Produto produto) void
        +getQuantidade() int
        +setQuantidade(int quantidade) void
        +getData() String
        +setData(String data) void
        +registrar() boolean
        +mostrarMovimentacao() void
        +toString() String
    }
    Estoque "1" *-- "1..*" Produto : contem
    MovimentacaoEstoque "1" --> "1" Produto : movimenta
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
  + adicionarEstoque(quantidadeAdicionada : int) : void
  + retirarEstoque(quantidadeRetirada : int) : boolean
  + mostrarEstoque() : void
  + toString() : String
}

class Estoque {
  - nome : String
  - produtos : List<Produto>
  + Estoque(nome : String)
  + getNome() : String
  + setNome(nome : String) : void
  + getProdutos() : List<Produto>
  + adicionarProduto(produto : Produto) : void
  + buscarProduto(nomeProduto : String) : Produto
  + mostrarEstoque() : void
  + toString() : String
}

class MovimentacaoEstoque {
  - tipo : String
  - produto : Produto
  - quantidade : int
  - data : String
  + MovimentacaoEstoque(tipo : String, produto : Produto, quantidade : int, data : String)
  + getTipo() : String
  + setTipo(tipo : String) : void
  + getProduto() : Produto
  + setProduto(produto : Produto) : void
  + getQuantidade() : int
  + setQuantidade(quantidade : int) : void
  + getData() : String
  + setData(data : String) : void
  + registrar() : boolean
  + mostrarMovimentacao() : void
  + toString() : String
}

Estoque "1" *-- "1..*" Produto : contem
MovimentacaoEstoque "1" --> "1" Produto : movimenta
@enduml
```

## Relacionamentos

- `Estoque` contém um ou mais `Produto`s (composição 1 para 1..*).
- `MovimentacaoEstoque` movimenta um `Produto` (associação 1 para 1).
- `retirarEstoque()` nunca deixa a quantidade negativa: se a retirada for maior que o estoque, mostra a mensagem de erro e devolve `false`.

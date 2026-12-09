# Diagrama UML — Atividade 19: Diagramas da UML

Este é o diagrama de **classes**: mostra as classes e seus relacionamentos.
O diagrama de casos de uso mostra funcionalidades e atores, e o de sequência
mostra as interações ao longo do tempo.

## Diagrama em Mermaid

```mermaid
classDiagram
    class Usuario {
        -String nome
        -String email
        +Usuario(String nome, String email)
        +String getNome()
        +void setNome(String nome)
        +String getEmail()
        +void setEmail(String email)
        +void exibir()
    }
    class Produto {
        -String nome
        -double preco
        +Produto(String nome, double preco)
        +String getNome()
        +void setNome(String nome)
        +double getPreco()
        +void setPreco(double preco)
        +void exibir()
    }
    class Pedido {
        -int numero
        -double total
        -Usuario cliente
        -Produto produto
        +Pedido(int numero, Usuario cliente, Produto produto)
        +int getNumero()
        +void setNumero(int numero)
        +double getTotal()
        +Usuario getCliente()
        +void setCliente(Usuario cliente)
        +Produto getProduto()
        +void setProduto(Produto produto)
        +void exibir()
    }
    Pedido "1" --> "1" Usuario : feito por
    Pedido "1" --> "1" Produto : contem
```

## Código PlantUML

```plantuml
@startuml
class Usuario {
  - nome : String
  - email : String
  + Usuario(nome : String, email : String)
  + getNome() : String
  + setNome(nome : String) : void
  + getEmail() : String
  + setEmail(email : String) : void
  + exibir() : void
}

class Produto {
  - nome : String
  - preco : double
  + Produto(nome : String, preco : double)
  + getNome() : String
  + setNome(nome : String) : void
  + getPreco() : double
  + setPreco(preco : double) : void
  + exibir() : void
}

class Pedido {
  - numero : int
  - total : double
  - cliente : Usuario
  - produto : Produto
  + Pedido(numero : int, cliente : Usuario, produto : Produto)
  + getNumero() : int
  + setNumero(numero : int) : void
  + getTotal() : double
  + getCliente() : Usuario
  + setCliente(cliente : Usuario) : void
  + getProduto() : Produto
  + setProduto(produto : Produto) : void
  + exibir() : void
}

Pedido "1" --> "1" Usuario : feito por
Pedido "1" --> "1" Produto : contem
@enduml
```

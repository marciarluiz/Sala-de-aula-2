# Diagrama UML — Atividade 02 — Sistema de Animais

Diagrama de classes da atividade **Atividade 02 — Sistema de Animais**.

## Mermaid

```mermaid
classDiagram
    class Animal {
        -String nome
        -int idade
        +Animal(String nome, int idade)
        +getNome() String
        +setNome(String nome) void
        +getIdade() int
        +setIdade(int idade) void
        +emitirSom() void
        +exibirDados() void
    }
    class Cachorro {
        -String raca
        +Cachorro(String nome, int idade, String raca)
        +getRaca() String
        +setRaca(String raca) void
        +emitirSom() void
        +exibirDados() void
    }
    class Gato {
        -String cor
        +Gato(String nome, int idade, String cor)
        +getCor() String
        +setCor(String cor) void
        +emitirSom() void
        +exibirDados() void
    }
    Cachorro --|> Animal
    Gato --|> Animal
```

## PlantUML

```plantuml
@startuml
class Animal {
    - nome : String
    - idade : int
    + Animal(String nome, int idade)
    + getNome() : String
    + setNome(String nome) : void
    + getIdade() : int
    + setIdade(int idade) : void
    + emitirSom() : void
    + exibirDados() : void
}
class Cachorro {
    - raca : String
    + Cachorro(String nome, int idade, String raca)
    + getRaca() : String
    + setRaca(String raca) : void
    + emitirSom() : void
    + exibirDados() : void
}
class Gato {
    - cor : String
    + Gato(String nome, int idade, String cor)
    + getCor() : String
    + setCor(String cor) : void
    + emitirSom() : void
    + exibirDados() : void
}
Animal <|-- Cachorro
Animal <|-- Gato
@enduml
```

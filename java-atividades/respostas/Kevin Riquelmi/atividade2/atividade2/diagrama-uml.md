# Diagrama UML — Atividade 2: Sistema de Animais

Diagrama de classes em Mermaid (pode ser aberto no diagrams.net / draw.io, no GitHub ou no Mermaid Live Editor). O mesmo diagrama está no arquivo `diagrama-uml.puml` em PlantUML.

```mermaid
classDiagram
    class Animal {
        -String nome
        -int idade
        +Animal(String nome, int idade)
        +getNome() String
        +getIdade() int
        +emitirSom() void
        +exibirDados() void
    }
    class Cachorro {
        -String raca
        +Cachorro(String nome, int idade, String raca)
        +emitirSom() void
        +exibirDados() void
    }
    class Gato {
        -String cor
        +Gato(String nome, int idade, String cor)
        +emitirSom() void
        +exibirDados() void
    }
    Cachorro --|> Animal
    Gato --|> Animal
```

Relacionamentos de herança: Cachorro, Gato herdam de Animal (extends).
Atributos privados (-), métodos públicos (+).

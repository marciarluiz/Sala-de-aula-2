# Diagrama UML de Classes — Atividade 2: Sistema de Animais

Autor: João Vitor Pereira Maciel. Diagrama em Mermaid; a versão em PlantUML está em `diagrama-uml.puml`.
Legenda de visibilidade: `+` público, `-` privado, `#` protegido.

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

Herança: Cachorro e Gato estendem Animal (palavra-chave `extends`).

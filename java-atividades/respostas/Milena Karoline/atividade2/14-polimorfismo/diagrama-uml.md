# Diagrama UML — Atividade 14: Polimorfismo

`Cachorro` e `Gato` sobrescrevem `emitirSom()` de `Animal`.

## Diagrama em Mermaid

```mermaid
classDiagram
    class Animal {
        -String nome
        +Animal(String nome)
        +String getNome()
        +void setNome(String nome)
        +void emitirSom()
    }
    class Cachorro {
        +Cachorro(String nome)
        +void emitirSom()
    }
    class Gato {
        +Gato(String nome)
        +void emitirSom()
    }
    Animal <|-- Cachorro
    Animal <|-- Gato
```

## Código PlantUML

```plantuml
@startuml
class Animal {
  - nome : String
  + Animal(nome : String)
  + getNome() : String
  + setNome(nome : String) : void
  + emitirSom() : void
}

class Cachorro {
  + Cachorro(nome : String)
  + emitirSom() : void
}

class Gato {
  + Gato(nome : String)
  + emitirSom() : void
}

Animal <|-- Cachorro
Animal <|-- Gato
@enduml
```

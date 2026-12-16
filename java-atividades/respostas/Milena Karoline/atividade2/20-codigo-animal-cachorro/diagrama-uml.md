# Diagrama UML — Atividade 20: Código Animal e Cachorro

`Cachorro` herda de `Animal` e sobrescreve `emitirSom()` ("Au au!"). `Dono`
é uma classe de apoio.

## Diagrama em Mermaid

```mermaid
classDiagram
    class Animal {
        +void emitirSom()
    }
    class Cachorro {
        +void emitirSom()
    }
    class Dono {
        -String nome
        -Cachorro cachorro
        +Dono(String nome, Cachorro cachorro)
        +String getNome()
        +void setNome(String nome)
        +Cachorro getCachorro()
        +void setCachorro(Cachorro cachorro)
        +void chamarCachorro()
    }
    Animal <|-- Cachorro
    Dono "1" --> "1" Cachorro : possui
```

## Código PlantUML

```plantuml
@startuml
class Animal {
  + emitirSom() : void
}

class Cachorro {
  + emitirSom() : void
}

class Dono {
  - nome : String
  - cachorro : Cachorro
  + Dono(nome : String, cachorro : Cachorro)
  + getNome() : String
  + setNome(nome : String) : void
  + getCachorro() : Cachorro
  + setCachorro(cachorro : Cachorro) : void
  + chamarCachorro() : void
}

Animal <|-- Cachorro
Dono "1" --> "1" Cachorro : possui
@enduml
```

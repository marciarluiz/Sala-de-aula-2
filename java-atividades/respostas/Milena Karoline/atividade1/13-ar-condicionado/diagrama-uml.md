# Atividade 13 — Ar-Condicionado — Diagrama UML

## Diagrama de classes (Mermaid)

```mermaid
classDiagram
    class ArCondicionado {
        -String marca
        -int temperatura
        -boolean ligado
        +ArCondicionado(String marca, int temperatura)
        +getMarca() String
        +setMarca(String marca) void
        +getTemperatura() int
        +setTemperatura(int temperatura) void
        +isLigado() boolean
        +ligar() void
        +desligar() void
        +aumentarTemperatura() void
        +diminuirTemperatura() void
        +mostrarEstado() void
        +toString() String
    }
    class ControleRemoto {
        -String modelo
        -ArCondicionado arCondicionado
        +ControleRemoto(String modelo, ArCondicionado arCondicionado)
        +getModelo() String
        +setModelo(String modelo) void
        +getArCondicionado() ArCondicionado
        +setArCondicionado(ArCondicionado arCondicionado) void
        +ligar() void
        +desligar() void
        +aumentarTemperatura() void
        +diminuirTemperatura() void
        +toString() String
    }
    class Ambiente {
        -String nome
        -ArCondicionado arCondicionado
        +Ambiente(String nome, ArCondicionado arCondicionado)
        +getNome() String
        +setNome(String nome) void
        +getArCondicionado() ArCondicionado
        +setArCondicionado(ArCondicionado arCondicionado) void
        +mostrarAmbiente() void
        +toString() String
    }
    ControleRemoto "1" --> "1" ArCondicionado : controla
    Ambiente "1" --> "1" ArCondicionado : possui
```

## Diagrama de classes (PlantUML)

```plantuml
@startuml
class ArCondicionado {
  - marca : String
  - temperatura : int
  - ligado : boolean
  + ArCondicionado(marca : String, temperatura : int)
  + getMarca() : String
  + setMarca(marca : String) : void
  + getTemperatura() : int
  + setTemperatura(temperatura : int) : void
  + isLigado() : boolean
  + ligar() : void
  + desligar() : void
  + aumentarTemperatura() : void
  + diminuirTemperatura() : void
  + mostrarEstado() : void
  + toString() : String
}

class ControleRemoto {
  - modelo : String
  - arCondicionado : ArCondicionado
  + ControleRemoto(modelo : String, arCondicionado : ArCondicionado)
  + getModelo() : String
  + setModelo(modelo : String) : void
  + getArCondicionado() : ArCondicionado
  + setArCondicionado(arCondicionado : ArCondicionado) : void
  + ligar() : void
  + desligar() : void
  + aumentarTemperatura() : void
  + diminuirTemperatura() : void
  + toString() : String
}

class Ambiente {
  - nome : String
  - arCondicionado : ArCondicionado
  + Ambiente(nome : String, arCondicionado : ArCondicionado)
  + getNome() : String
  + setNome(nome : String) : void
  + getArCondicionado() : ArCondicionado
  + setArCondicionado(arCondicionado : ArCondicionado) : void
  + mostrarAmbiente() : void
  + toString() : String
}

ControleRemoto "1" --> "1" ArCondicionado : controla
Ambiente "1" --> "1" ArCondicionado : possui
@enduml
```

## Relacionamentos

- `ControleRemoto` controla um `ArCondicionado` (associação 1 para 1).
- `Ambiente` possui um `ArCondicionado` (associação 1 para 1).
- A temperatura é limitada entre 16 e 30 graus e só muda com o aparelho ligado.

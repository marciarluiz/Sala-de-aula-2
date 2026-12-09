# Atividade 08 — Lâmpada Inteligente — Diagrama UML

## Diagrama de classes (Mermaid)

```mermaid
classDiagram
    class Lampada {
        -String cor
        -int potencia
        -boolean ligada
        +Lampada(String cor, int potencia)
        +Lampada(String cor, int potencia, boolean ligada)
        +getCor() String
        +setCor(String cor) void
        +getPotencia() int
        +setPotencia(int potencia) void
        +isLigada() boolean
        +setLigada(boolean ligada) void
        +ligar() void
        +desligar() void
        +mostrarEstado() void
        +toString() String
    }
    class Interruptor {
        -int numero
        -Lampada lampada
        +Interruptor(int numero, Lampada lampada)
        +getNumero() int
        +setNumero(int numero) void
        +getLampada() Lampada
        +setLampada(Lampada lampada) void
        +ligarLampada() void
        +desligarLampada() void
        +alternar() void
        +toString() String
    }
    class Comodo {
        -String nome
        -List~Lampada~ lampadas
        +Comodo(String nome)
        +getNome() String
        +setNome(String nome) void
        +getLampadas() List~Lampada~
        +adicionarLampada(Lampada lampada) void
        +mostrarComodo() void
        +toString() String
    }
    Interruptor "1" --> "1" Lampada : controla
    Comodo "1" *-- "1..*" Lampada : contem
```

## Diagrama de classes (PlantUML)

```plantuml
@startuml
class Lampada {
  - cor : String
  - potencia : int
  - ligada : boolean
  + Lampada(cor : String, potencia : int)
  + Lampada(cor : String, potencia : int, ligada : boolean)
  + getCor() : String
  + setCor(cor : String) : void
  + getPotencia() : int
  + setPotencia(potencia : int) : void
  + isLigada() : boolean
  + setLigada(ligada : boolean) : void
  + ligar() : void
  + desligar() : void
  + mostrarEstado() : void
  + toString() : String
}

class Interruptor {
  - numero : int
  - lampada : Lampada
  + Interruptor(numero : int, lampada : Lampada)
  + getNumero() : int
  + setNumero(numero : int) : void
  + getLampada() : Lampada
  + setLampada(lampada : Lampada) : void
  + ligarLampada() : void
  + desligarLampada() : void
  + alternar() : void
  + toString() : String
}

class Comodo {
  - nome : String
  - lampadas : List<Lampada>
  + Comodo(nome : String)
  + getNome() : String
  + setNome(nome : String) : void
  + getLampadas() : List<Lampada>
  + adicionarLampada(lampada : Lampada) : void
  + mostrarComodo() : void
  + toString() : String
}

Interruptor "1" --> "1" Lampada : controla
Comodo "1" *-- "1..*" Lampada : contem
@enduml
```

## Relacionamentos

- `Interruptor` controla uma `Lampada` (associação 1 para 1).
- `Comodo` contém uma ou mais `Lampada`s (composição 1 para 1..*).

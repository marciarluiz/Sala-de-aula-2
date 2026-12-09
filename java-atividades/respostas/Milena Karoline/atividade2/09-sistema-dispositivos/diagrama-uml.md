# Diagrama UML — Atividade 09 — Sistema de Dispositivos

Diagrama de classes da atividade **Atividade 09 — Sistema de Dispositivos**.

## Mermaid

```mermaid
classDiagram
    class Dispositivo {
        -String marca
        -boolean ligado
        +Dispositivo(String marca)
        +getMarca() String
        +setMarca(String marca) void
        +getLigado() boolean
        +setLigado(boolean ligado) void
        +ligar() void
        +desligar() void
        +exibirEstado() void
    }
    class Televisao {
        -int canal
        +Televisao(String marca, int canal)
        +getCanal() int
        +setCanal(int canal) void
        +ligar() void
        +exibirEstado() void
    }
    class Computador {
        -String sistemaOperacional
        +Computador(String marca, String sistemaOperacional)
        +getSistemaOperacional() String
        +setSistemaOperacional(String sistemaOperacional) void
        +ligar() void
        +exibirEstado() void
    }
    Televisao --|> Dispositivo
    Computador --|> Dispositivo
```

## PlantUML

```plantuml
@startuml
class Dispositivo {
    - marca : String
    - ligado : boolean
    + Dispositivo(String marca)
    + getMarca() : String
    + setMarca(String marca) : void
    + getLigado() : boolean
    + setLigado(boolean ligado) : void
    + ligar() : void
    + desligar() : void
    + exibirEstado() : void
}
class Televisao {
    - canal : int
    + Televisao(String marca, int canal)
    + getCanal() : int
    + setCanal(int canal) : void
    + ligar() : void
    + exibirEstado() : void
}
class Computador {
    - sistemaOperacional : String
    + Computador(String marca, String sistemaOperacional)
    + getSistemaOperacional() : String
    + setSistemaOperacional(String sistemaOperacional) : void
    + ligar() : void
    + exibirEstado() : void
}
Dispositivo <|-- Televisao
Dispositivo <|-- Computador
@enduml
```

# Atividade 11 — Controle de Televisão — Diagrama UML

## Diagrama de classes (Mermaid)

```mermaid
classDiagram
    class Televisao {
        -String marca
        -int volume
        -int canal
        +Televisao(String marca, int volume, int canal)
        +getMarca() String
        +setMarca(String marca) void
        +getVolume() int
        +setVolume(int volume) void
        +getCanal() int
        +setCanal(int canal) void
        +aumentarVolume() void
        +diminuirVolume() void
        +mudarCanal(int novoCanal) void
        +mostrarEstado() void
        +toString() String
    }
    class ControleRemoto {
        -String modelo
        -Televisao televisao
        +ControleRemoto(String modelo, Televisao televisao)
        +getModelo() String
        +setModelo(String modelo) void
        +getTelevisao() Televisao
        +setTelevisao(Televisao televisao) void
        +aumentarVolume() void
        +diminuirVolume() void
        +mudarCanal(int novoCanal) void
        +mudarCanal(Canal canal) void
        +toString() String
    }
    class Canal {
        -int numero
        -String nome
        +Canal(int numero, String nome)
        +getNumero() int
        +setNumero(int numero) void
        +getNome() String
        +setNome(String nome) void
        +toString() String
    }
    ControleRemoto "1" --> "1" Televisao : controla
    ControleRemoto "1" --> "1" Canal : sintoniza
    Televisao "1" --> "1" Canal : exibe
```

## Diagrama de classes (PlantUML)

```plantuml
@startuml
class Televisao {
  - marca : String
  - volume : int
  - canal : int
  + Televisao(marca : String, volume : int, canal : int)
  + getMarca() : String
  + setMarca(marca : String) : void
  + getVolume() : int
  + setVolume(volume : int) : void
  + getCanal() : int
  + setCanal(canal : int) : void
  + aumentarVolume() : void
  + diminuirVolume() : void
  + mudarCanal(novoCanal : int) : void
  + mostrarEstado() : void
  + toString() : String
}

class ControleRemoto {
  - modelo : String
  - televisao : Televisao
  + ControleRemoto(modelo : String, televisao : Televisao)
  + getModelo() : String
  + setModelo(modelo : String) : void
  + getTelevisao() : Televisao
  + setTelevisao(televisao : Televisao) : void
  + aumentarVolume() : void
  + diminuirVolume() : void
  + mudarCanal(novoCanal : int) : void
  + mudarCanal(canal : Canal) : void
  + toString() : String
}

class Canal {
  - numero : int
  - nome : String
  + Canal(numero : int, nome : String)
  + getNumero() : int
  + setNumero(numero : int) : void
  + getNome() : String
  + setNome(nome : String) : void
  + toString() : String
}

ControleRemoto "1" --> "1" Televisao : controla
ControleRemoto "1" --> "1" Canal : sintoniza
Televisao "1" --> "1" Canal : exibe
@enduml
```

## Relacionamentos

- `ControleRemoto` controla uma `Televisao` (associação 1 para 1).
- `ControleRemoto` sintoniza um `Canal` (associação 1 para 1).
- `Televisao` exibe o `Canal` atual (associação 1 para 1).
- O volume é limitado entre 0 e 100.

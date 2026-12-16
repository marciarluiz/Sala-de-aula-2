# Diagrama UML de Classes — Atividade 9: Sistema de Dispositivos Eletrônicos

Autor: João Vitor Pereira Maciel. Diagrama em Mermaid; a versão em PlantUML está em `diagrama-uml.puml`.
Legenda de visibilidade: `+` público, `-` privado, `#` protegido.

```mermaid
classDiagram
    class Dispositivo {
        -String marca
        -boolean ligado
        +Dispositivo(String marca)
        +getMarca() String
        +setMarca(String marca) void
        +isLigado() boolean
        #setLigado(boolean ligado) void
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
    }
    class Computador {
        -String sistemaOperacional
        +Computador(String marca, String sistemaOperacional)
        +getSistemaOperacional() String
        +setSistemaOperacional(String sistemaOperacional) void
        +ligar() void
    }
    Televisao --|> Dispositivo
    Computador --|> Dispositivo
```

Herança: Televisao e Computador estendem Dispositivo (palavra-chave `extends`).

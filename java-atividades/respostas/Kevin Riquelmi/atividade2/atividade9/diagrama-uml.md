# Diagrama UML — Atividade 9: Sistema de Dispositivos Eletrônicos

Diagrama de classes em Mermaid (pode ser aberto no diagrams.net / draw.io, no GitHub ou no Mermaid Live Editor). O mesmo diagrama está no arquivo `diagrama-uml.puml` em PlantUML.

```mermaid
classDiagram
    class Dispositivo {
        -String marca
        -boolean ligado
        +Dispositivo(String marca)
        +ligar() void
        +desligar() void
        +exibirEstado() void
    }
    class Televisao {
        -int canal
        +Televisao(String marca, int canal)
        +ligar() void
    }
    class Computador {
        -String sistemaOperacional
        +Computador(String marca, String sistemaOperacional)
        +ligar() void
    }
    Televisao --|> Dispositivo
    Computador --|> Dispositivo
```

Relacionamentos de herança: Televisao, Computador herdam de Dispositivo (extends).
Atributos privados (-), métodos públicos (+).

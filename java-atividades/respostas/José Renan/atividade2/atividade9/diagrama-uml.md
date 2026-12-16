# Diagrama de classes — Atividade 9: Sistema de Dispositivos Eletrônicos

Representação em Mermaid do diagrama UML (o mesmo desenho está em PlantUML no arquivo `diagrama-uml.puml`).
Atributos privados levam o sinal `-` e os métodos públicos levam o sinal `+`.

```mermaid
classDiagram
    class Dispositivo {
        -String marca
        -boolean ligado
        +Dispositivo(String marca)
        +getMarca() String
        +setMarca(String marca) void
        +isLigado() boolean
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

Herança: Televisao estende Dispositivo, Computador estende Dispositivo.

# Diagrama de classes — Atividade 10: Sistema de Transporte

Representação em Mermaid do diagrama UML (o mesmo desenho está em PlantUML no arquivo `diagrama-uml.puml`).
Atributos privados levam o sinal `-` e os métodos públicos levam o sinal `+`.

```mermaid
classDiagram
    class Transporte {
        -String modelo
        -int capacidadePassageiros
        +Transporte(String modelo, int capacidadePassageiros)
        +getModelo() String
        +setModelo(String modelo) void
        +getCapacidadePassageiros() int
        +setCapacidadePassageiros(int capacidadePassageiros) void
        +mover() void
        +exibirInformacoes() void
    }
    class Onibus {
        -double tarifa
        +Onibus(String modelo, int capacidadePassageiros, double tarifa)
        +getTarifa() double
        +setTarifa(double tarifa) void
        +mover() void
        +exibirInformacoes() void
    }
    class Bicicleta {
        -String tipo
        +Bicicleta(String modelo, int capacidadePassageiros, String tipo)
        +getTipo() String
        +setTipo(String tipo) void
        +mover() void
        +exibirInformacoes() void
    }
    Onibus --|> Transporte
    Bicicleta --|> Transporte
```

Herança: Onibus estende Transporte, Bicicleta estende Transporte.

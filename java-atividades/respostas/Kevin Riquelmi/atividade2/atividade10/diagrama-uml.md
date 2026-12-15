# Diagrama UML — Atividade 10: Sistema de Transporte

Diagrama de classes em Mermaid (pode ser aberto no diagrams.net / draw.io, no GitHub ou no Mermaid Live Editor). O mesmo diagrama está no arquivo `diagrama-uml.puml` em PlantUML.

```mermaid
classDiagram
    class Transporte {
        -String modelo
        -int capacidadePassageiros
        +Transporte(String modelo, int capacidadePassageiros)
        +mover() void
        +exibirInformacoes() void
    }
    class Onibus {
        -double tarifa
        +Onibus(String modelo, int capacidadePassageiros, double tarifa)
        +mover() void
        +exibirInformacoes() void
    }
    class Bicicleta {
        -String tipo
        +Bicicleta(String modelo, int capacidadePassageiros, String tipo)
        +mover() void
        +exibirInformacoes() void
    }
    Onibus --|> Transporte
    Bicicleta --|> Transporte
```

Relacionamentos de herança: Onibus, Bicicleta herdam de Transporte (extends).
Atributos privados (-), métodos públicos (+).

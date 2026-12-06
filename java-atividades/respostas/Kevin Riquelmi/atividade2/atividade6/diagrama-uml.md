# Diagrama UML — Atividade 6: Sistema de Formas Geométricas

Diagrama de classes em Mermaid (pode ser aberto no diagrams.net / draw.io, no GitHub ou no Mermaid Live Editor). O mesmo diagrama está no arquivo `diagrama-uml.puml` em PlantUML.

```mermaid
classDiagram
    class FormaGeometrica {
        <<abstract>>
        +calcularArea() double*
        +exibirResultado() void
    }
    class Circulo {
        -double raio
        +Circulo(double raio)
        +calcularArea() double
        +exibirResultado() void
    }
    class Retangulo {
        -double base
        -double altura
        +Retangulo(double base, double altura)
        +calcularArea() double
        +exibirResultado() void
    }
    Circulo --|> FormaGeometrica
    Retangulo --|> FormaGeometrica
```

Relacionamentos de herança: Circulo, Retangulo herdam de FormaGeometrica (extends).
Atributos privados (-), métodos públicos (+).

# Diagrama UML — Atividade 06 — Formas Geométricas

Diagrama de classes da atividade **Atividade 06 — Formas Geométricas**.

## Mermaid

```mermaid
classDiagram
    class FormaGeometrica {
        +FormaGeometrica()
        +calcularArea() double
        +exibirResultado() void
    }
    class Circulo {
        -double raio
        +Circulo(double raio)
        +getRaio() double
        +setRaio(double raio) void
        +calcularArea() double
        +exibirResultado() void
    }
    class Retangulo {
        -double base
        -double altura
        +Retangulo(double base, double altura)
        +getBase() double
        +setBase(double base) void
        +getAltura() double
        +setAltura(double altura) void
        +calcularArea() double
        +exibirResultado() void
    }
    Circulo --|> FormaGeometrica
    Retangulo --|> FormaGeometrica
```

## PlantUML

```plantuml
@startuml
abstract class FormaGeometrica {
    + FormaGeometrica()
    + calcularArea() : double
    + exibirResultado() : void
}
class Circulo {
    - raio : double
    + Circulo(double raio)
    + getRaio() : double
    + setRaio(double raio) : void
    + calcularArea() : double
    + exibirResultado() : void
}
class Retangulo {
    - base : double
    - altura : double
    + Retangulo(double base, double altura)
    + getBase() : double
    + setBase(double base) : void
    + getAltura() : double
    + setAltura(double altura) : void
    + calcularArea() : double
    + exibirResultado() : void
}
FormaGeometrica <|-- Circulo
FormaGeometrica <|-- Retangulo
@enduml
```

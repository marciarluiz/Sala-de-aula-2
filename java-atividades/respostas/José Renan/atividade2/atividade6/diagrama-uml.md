# Diagrama de classes — Atividade 6: Sistema de Formas Geométricas

Representação em Mermaid do diagrama UML (o mesmo desenho está em PlantUML no arquivo `diagrama-uml.puml`).
Atributos privados levam o sinal `-` e os métodos públicos levam o sinal `+`.

```mermaid
classDiagram
    class FormaGeometrica {
        <<abstract>>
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

Herança: Circulo estende FormaGeometrica, Retangulo estende FormaGeometrica.

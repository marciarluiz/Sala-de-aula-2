# Diagrama UML de Classes — Atividade 6: Sistema de Formas Geométricas

Autor: João Vitor Pereira Maciel. Diagrama em Mermaid; a versão em PlantUML está em `diagrama-uml.puml`.
Legenda de visibilidade: `+` público, `-` privado, `#` protegido.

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

Herança: Circulo e Retangulo estendem FormaGeometrica (palavra-chave `extends`).

# UML — Sistema de Formas Geométricas

Diagrama de classes (renderizado automaticamente pelo GitHub; também pode ser colado em https://mermaid.live ou redesenhado no draw.io).

Legenda: `+` público · `-` privado · `#` protegido · seta com triângulo vazado = herança (`extends`) · `*` = método abstrato

```mermaid
classDiagram
class FormaGeometrica {
  <<abstract>>
  +calcularArea()* double
  +exibirResultado() void
}
class Circulo {
  -raio : double
  +Circulo(raio : double)
  +getRaio() double
  +setRaio(raio : double) void
  +calcularArea() double
}
class Retangulo {
  -base : double
  -altura : double
  +Retangulo(base : double, altura : double)
  +getBase() double
  +setBase(base : double) void
  +getAltura() double
  +setAltura(altura : double) void
  +calcularArea() double
}
FormaGeometrica <|-- Circulo
FormaGeometrica <|-- Retangulo
```

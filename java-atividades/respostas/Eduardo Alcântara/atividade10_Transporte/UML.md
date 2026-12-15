# UML — Sistema de Transporte

Diagrama de classes (renderizado automaticamente pelo GitHub; também pode ser colado em https://mermaid.live ou redesenhado no draw.io).

Legenda: `+` público · `-` privado · `#` protegido · seta com triângulo vazado = herança (`extends`)

```mermaid
classDiagram
class Transporte {
  -modelo : String
  -capacidadePassageiros : int
  +Transporte(modelo : String, capacidadePassageiros : int)
  +getModelo() String
  +setModelo(modelo : String) void
  +getCapacidadePassageiros() int
  +setCapacidadePassageiros(capacidadePassageiros : int) void
  +mover() void
  +exibirInformacoes() void
}
class Onibus {
  -tarifa : double
  +Onibus(modelo : String, capacidadePassageiros : int, tarifa : double)
  +getTarifa() double
  +setTarifa(tarifa : double) void
  +mover() void
  +exibirInformacoes() void
}
class Bicicleta {
  -tipo : String
  +Bicicleta(modelo : String, capacidadePassageiros : int, tipo : String)
  +getTipo() String
  +setTipo(tipo : String) void
  +mover() void
  +exibirInformacoes() void
}
Transporte <|-- Onibus
Transporte <|-- Bicicleta
```

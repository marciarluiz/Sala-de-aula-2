# UML — Sistema de Veículos

Diagrama de classes (renderizado automaticamente pelo GitHub; também pode ser colado em https://mermaid.live ou redesenhado no draw.io).

Legenda: `+` público · `-` privado · `#` protegido · seta com triângulo vazado = herança (`extends`)

```mermaid
classDiagram
class Veiculo {
  -marca : String
  -modelo : String
  -ano : int
  +Veiculo(marca : String, modelo : String, ano : int)
  +getMarca() String
  +setMarca(marca : String) void
  +getModelo() String
  +setModelo(modelo : String) void
  +getAno() int
  +setAno(ano : int) void
  +ligar() void
  +exibirInformacoes() void
}
class Carro {
  -numeroPortas : int
  +Carro(marca : String, modelo : String, ano : int, numeroPortas : int)
  +getNumeroPortas() int
  +setNumeroPortas(numeroPortas : int) void
  +ligar() void
  +exibirInformacoes() void
}
class Moto {
  -cilindradas : int
  +Moto(marca : String, modelo : String, ano : int, cilindradas : int)
  +getCilindradas() int
  +setCilindradas(cilindradas : int) void
  +ligar() void
  +exibirInformacoes() void
}
Veiculo <|-- Carro
Veiculo <|-- Moto
```

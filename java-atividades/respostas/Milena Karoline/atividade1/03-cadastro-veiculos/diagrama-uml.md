# Diagrama UML - Cadastro de Veiculos

## Diagrama de classes (Mermaid)

```mermaid
classDiagram
class Carro {
  -String modelo
  -String marca
  -int ano
  -boolean ligado
  +Carro(String modelo, String marca, int ano)
  +getModelo() String
  +setModelo(String modelo) void
  +getMarca() String
  +setMarca(String marca) void
  +getAno() int
  +setAno(int ano) void
  +isLigado() boolean
  +setLigado(boolean ligado) void
  +ligar() void
  +desligar() void
  +exibirInformacoes() void
}
class Motor {
  -String tipo
  -int potencia
  -Carro carro
  +Motor(String tipo, int potencia, Carro carro)
  +getTipo() String
  +setTipo(String tipo) void
  +getPotencia() int
  +setPotencia(int potencia) void
  +getCarro() Carro
  +setCarro(Carro carro) void
  +exibirDados() void
}
class Motorista {
  -String nome
  -String cnh
  -Carro carro
  +Motorista(String nome, String cnh, Carro carro)
  +getNome() String
  +setNome(String nome) void
  +getCnh() String
  +setCnh(String cnh) void
  +getCarro() Carro
  +setCarro(Carro carro) void
  +exibirDados() void
}
class Main {
  +main(String[] args) void
}
Carro "1" *-- "1" Motor : tem
Motorista "1" --> "1" Carro : dirige
Main ..> Carro : usa
Main ..> Motor : usa
Main ..> Motorista : usa
```

## Diagrama de classes (PlantUML)

```plantuml
@startuml
class Carro {
  - modelo : String
  - marca : String
  - ano : int
  - ligado : boolean
  + Carro(modelo : String, marca : String, ano : int)
  + getModelo() : String
  + setModelo(modelo : String) : void
  + getMarca() : String
  + setMarca(marca : String) : void
  + getAno() : int
  + setAno(ano : int) : void
  + isLigado() : boolean
  + setLigado(ligado : boolean) : void
  + ligar() : void
  + desligar() : void
  + exibirInformacoes() : void
}
class Motor {
  - tipo : String
  - potencia : int
  - carro : Carro
  + Motor(tipo : String, potencia : int, carro : Carro)
  + getTipo() : String
  + setTipo(tipo : String) : void
  + getPotencia() : int
  + setPotencia(potencia : int) : void
  + getCarro() : Carro
  + setCarro(carro : Carro) : void
  + exibirDados() : void
}
class Motorista {
  - nome : String
  - cnh : String
  - carro : Carro
  + Motorista(nome : String, cnh : String, carro : Carro)
  + getNome() : String
  + setNome(nome : String) : void
  + getCnh() : String
  + setCnh(cnh : String) : void
  + getCarro() : Carro
  + setCarro(carro : Carro) : void
  + exibirDados() : void
}
class Main {
  + main(args : String[]) : void
}
Carro "1" *-- "1" Motor : tem
Motorista "1" --> "1" Carro : dirige
Main ..> Carro : usa
Main ..> Motor : usa
Main ..> Motorista : usa
@enduml
```

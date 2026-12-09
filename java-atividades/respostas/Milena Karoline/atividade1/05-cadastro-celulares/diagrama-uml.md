# Diagrama UML - Cadastro de Celulares

## Diagrama de classes (Mermaid)

```mermaid
classDiagram
class Celular {
  -String marca
  -String modelo
  -int bateria
  +Celular(String marca, String modelo, int bateria)
  +getMarca() String
  +setMarca(String marca) void
  +getModelo() String
  +setModelo(String modelo) void
  +getBateria() int
  +setBateria(int bateria) void
  +ligar() void
  +exibirInformacoes() void
  +carregarBateria(int carga) void
}
class Bateria {
  -int capacidade
  -int nivel
  +Bateria(int capacidade, int nivel)
  +getCapacidade() int
  +setCapacidade(int capacidade) void
  +getNivel() int
  +setNivel(int nivel) void
  +carregar(int carga) void
  +exibirDados() void
}
class Carregador {
  -String marca
  -int potencia
  +Carregador(String marca, int potencia)
  +getMarca() String
  +setMarca(String marca) void
  +getPotencia() int
  +setPotencia(int potencia) void
  +carregarCelular(Celular celular) void
  +exibirDados() void
}
class Main {
  +main(String[] args) void
}
Celular "1" *-- "1" Bateria : tem
Carregador "1" --> "1" Celular : carrega
Main ..> Celular : usa
Main ..> Bateria : usa
Main ..> Carregador : usa
```

## Diagrama de classes (PlantUML)

```plantuml
@startuml
class Celular {
  - marca : String
  - modelo : String
  - bateria : int
  + Celular(marca : String, modelo : String, bateria : int)
  + getMarca() : String
  + setMarca(marca : String) : void
  + getModelo() : String
  + setModelo(modelo : String) : void
  + getBateria() : int
  + setBateria(bateria : int) : void
  + ligar() : void
  + exibirInformacoes() : void
  + carregarBateria(carga : int) : void
}
class Bateria {
  - capacidade : int
  - nivel : int
  + Bateria(capacidade : int, nivel : int)
  + getCapacidade() : int
  + setCapacidade(capacidade : int) : void
  + getNivel() : int
  + setNivel(nivel : int) : void
  + carregar(carga : int) : void
  + exibirDados() : void
}
class Carregador {
  - marca : String
  - potencia : int
  + Carregador(marca : String, potencia : int)
  + getMarca() : String
  + setMarca(marca : String) : void
  + getPotencia() : int
  + setPotencia(potencia : int) : void
  + carregarCelular(celular : Celular) : void
  + exibirDados() : void
}
class Main {
  + main(args : String[]) : void
}
Celular "1" *-- "1" Bateria : tem
Carregador "1" --> "1" Celular : carrega
Main ..> Celular : usa
Main ..> Bateria : usa
Main ..> Carregador : usa
@enduml
```

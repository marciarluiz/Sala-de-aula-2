# Diagrama UML - Cadastro de Animais

## Diagrama de classes (Mermaid)

```mermaid
classDiagram
class Cachorro {
  -String nome
  -String raca
  -int idade
  +Cachorro(String nome, String raca, int idade)
  +getNome() String
  +setNome(String nome) void
  +getRaca() String
  +setRaca(String raca) void
  +getIdade() int
  +setIdade(int idade) void
  +latir() void
  +brincar() void
  +exibirDados() void
}
class Dono {
  -String nome
  -String telefone
  -Cachorro cachorro
  +Dono(String nome, String telefone, Cachorro cachorro)
  +getNome() String
  +setNome(String nome) void
  +getTelefone() String
  +setTelefone(String telefone) void
  +getCachorro() Cachorro
  +setCachorro(Cachorro cachorro) void
  +exibirDados() void
}
class Brinquedo {
  -String nome
  -String tipo
  -Cachorro cachorro
  +Brinquedo(String nome, String tipo, Cachorro cachorro)
  +getNome() String
  +setNome(String nome) void
  +getTipo() String
  +setTipo(String tipo) void
  +getCachorro() Cachorro
  +setCachorro(Cachorro cachorro) void
  +exibirDados() void
}
class Main {
  +main(String[] args) void
}
Dono "1" --> "1" Cachorro : possui
Brinquedo "1" --> "1" Cachorro : pertence a
Main ..> Cachorro : usa
Main ..> Dono : usa
Main ..> Brinquedo : usa
```

## Diagrama de classes (PlantUML)

```plantuml
@startuml
class Cachorro {
  - nome : String
  - raca : String
  - idade : int
  + Cachorro(nome : String, raca : String, idade : int)
  + getNome() : String
  + setNome(nome : String) : void
  + getRaca() : String
  + setRaca(raca : String) : void
  + getIdade() : int
  + setIdade(idade : int) : void
  + latir() : void
  + brincar() : void
  + exibirDados() : void
}
class Dono {
  - nome : String
  - telefone : String
  - cachorro : Cachorro
  + Dono(nome : String, telefone : String, cachorro : Cachorro)
  + getNome() : String
  + setNome(nome : String) : void
  + getTelefone() : String
  + setTelefone(telefone : String) : void
  + getCachorro() : Cachorro
  + setCachorro(cachorro : Cachorro) : void
  + exibirDados() : void
}
class Brinquedo {
  - nome : String
  - tipo : String
  - cachorro : Cachorro
  + Brinquedo(nome : String, tipo : String, cachorro : Cachorro)
  + getNome() : String
  + setNome(nome : String) : void
  + getTipo() : String
  + setTipo(tipo : String) : void
  + getCachorro() : Cachorro
  + setCachorro(cachorro : Cachorro) : void
  + exibirDados() : void
}
class Main {
  + main(args : String[]) : void
}
Dono "1" --> "1" Cachorro : possui
Brinquedo "1" --> "1" Cachorro : pertence a
Main ..> Cachorro : usa
Main ..> Dono : usa
Main ..> Brinquedo : usa
@enduml
```

# UML — Sistema de Animais

Diagrama de classes (renderizado automaticamente pelo GitHub; também pode ser colado em https://mermaid.live ou redesenhado no draw.io).

Legenda: `+` público · `-` privado · `#` protegido · seta com triângulo vazado = herança (`extends`)

```mermaid
classDiagram
class Animal {
  -nome : String
  -idade : int
  +Animal(nome : String, idade : int)
  +getNome() String
  +setNome(nome : String) void
  +getIdade() int
  +setIdade(idade : int) void
  +emitirSom() void
  +exibirDados() void
}
class Cachorro {
  -raca : String
  +Cachorro(nome : String, idade : int, raca : String)
  +getRaca() String
  +setRaca(raca : String) void
  +emitirSom() void
  +exibirDados() void
}
class Gato {
  -cor : String
  +Gato(nome : String, idade : int, cor : String)
  +getCor() String
  +setCor(cor : String) void
  +emitirSom() void
  +exibirDados() void
}
Animal <|-- Cachorro
Animal <|-- Gato
```

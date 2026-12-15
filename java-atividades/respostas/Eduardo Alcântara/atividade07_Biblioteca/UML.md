# UML — Sistema de Biblioteca

Diagrama de classes (renderizado automaticamente pelo GitHub; também pode ser colado em https://mermaid.live ou redesenhado no draw.io).

Legenda: `+` público · `-` privado · `#` protegido · seta com triângulo vazado = herança (`extends`)

```mermaid
classDiagram
class MaterialBiblioteca {
  -titulo : String
  -anoPublicacao : int
  +MaterialBiblioteca(titulo : String, anoPublicacao : int)
  +getTitulo() String
  +setTitulo(titulo : String) void
  +getAnoPublicacao() int
  +setAnoPublicacao(anoPublicacao : int) void
  +exibirInformacoes() void
  +calcularPrazoEmprestimo() int
}
class Livro {
  -autor : String
  +Livro(titulo : String, anoPublicacao : int, autor : String)
  +getAutor() String
  +setAutor(autor : String) void
  +calcularPrazoEmprestimo() int
  +exibirInformacoes() void
}
class Revista {
  -edicao : int
  +Revista(titulo : String, anoPublicacao : int, edicao : int)
  +getEdicao() int
  +setEdicao(edicao : int) void
  +calcularPrazoEmprestimo() int
  +exibirInformacoes() void
}
MaterialBiblioteca <|-- Livro
MaterialBiblioteca <|-- Revista
```

# Diagrama UML — Atividade 07 — Sistema de Biblioteca

Diagrama de classes da atividade **Atividade 07 — Sistema de Biblioteca**.

## Mermaid

```mermaid
classDiagram
    class MaterialBiblioteca {
        -String titulo
        -int anoPublicacao
        +MaterialBiblioteca(String titulo, int anoPublicacao)
        +getTitulo() String
        +setTitulo(String titulo) void
        +getAnoPublicacao() int
        +setAnoPublicacao(int anoPublicacao) void
        +calcularPrazoEmprestimo() int
        +exibirInformacoes() void
    }
    class Livro {
        -String autor
        +Livro(String titulo, int anoPublicacao, String autor)
        +getAutor() String
        +setAutor(String autor) void
        +calcularPrazoEmprestimo() int
        +exibirInformacoes() void
    }
    class Revista {
        -int edicao
        +Revista(String titulo, int anoPublicacao, int edicao)
        +getEdicao() int
        +setEdicao(int edicao) void
        +calcularPrazoEmprestimo() int
        +exibirInformacoes() void
    }
    Livro --|> MaterialBiblioteca
    Revista --|> MaterialBiblioteca
```

## PlantUML

```plantuml
@startuml
class MaterialBiblioteca {
    - titulo : String
    - anoPublicacao : int
    + MaterialBiblioteca(String titulo, int anoPublicacao)
    + getTitulo() : String
    + setTitulo(String titulo) : void
    + getAnoPublicacao() : int
    + setAnoPublicacao(int anoPublicacao) : void
    + calcularPrazoEmprestimo() : int
    + exibirInformacoes() : void
}
class Livro {
    - autor : String
    + Livro(String titulo, int anoPublicacao, String autor)
    + getAutor() : String
    + setAutor(String autor) : void
    + calcularPrazoEmprestimo() : int
    + exibirInformacoes() : void
}
class Revista {
    - edicao : int
    + Revista(String titulo, int anoPublicacao, int edicao)
    + getEdicao() : int
    + setEdicao(int edicao) : void
    + calcularPrazoEmprestimo() : int
    + exibirInformacoes() : void
}
MaterialBiblioteca <|-- Livro
MaterialBiblioteca <|-- Revista
@enduml
```

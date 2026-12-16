# Diagrama UML de Classes — Atividade 7: Sistema de Biblioteca

Autor: João Vitor Pereira Maciel. Diagrama em Mermaid; a versão em PlantUML está em `diagrama-uml.puml`.
Legenda de visibilidade: `+` público, `-` privado, `#` protegido.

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

Herança: Livro e Revista estendem MaterialBiblioteca (palavra-chave `extends`).

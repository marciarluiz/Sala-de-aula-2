# Diagrama de classes — Atividade 7: Sistema de Biblioteca

Representação em Mermaid do diagrama UML (o mesmo desenho está em PlantUML no arquivo `diagrama-uml.puml`).
Atributos privados levam o sinal `-` e os métodos públicos levam o sinal `+`.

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

Herança: Livro estende MaterialBiblioteca, Revista estende MaterialBiblioteca.

# Diagrama UML — Atividade 7: Sistema de Biblioteca

Diagrama de classes em Mermaid (pode ser aberto no diagrams.net / draw.io, no GitHub ou no Mermaid Live Editor). O mesmo diagrama está no arquivo `diagrama-uml.puml` em PlantUML.

```mermaid
classDiagram
    class MaterialBiblioteca {
        -String titulo
        -int anoPublicacao
        +MaterialBiblioteca(String titulo, int anoPublicacao)
        +calcularPrazoEmprestimo() int
        +exibirInformacoes() void
    }
    class Livro {
        -String autor
        +Livro(String titulo, int anoPublicacao, String autor)
        +calcularPrazoEmprestimo() int
        +exibirInformacoes() void
    }
    class Revista {
        -int edicao
        +Revista(String titulo, int anoPublicacao, int edicao)
        +calcularPrazoEmprestimo() int
        +exibirInformacoes() void
    }
    Livro --|> MaterialBiblioteca
    Revista --|> MaterialBiblioteca
```

Relacionamentos de herança: Livro, Revista herdam de MaterialBiblioteca (extends).
Atributos privados (-), métodos públicos (+).

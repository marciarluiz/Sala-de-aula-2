# Atividade 09 — Cadastro de Livros — Diagrama UML

## Diagrama de classes (Mermaid)

```mermaid
classDiagram
    class Livro {
        -String titulo
        -Autor autor
        -Editora editora
        -int numeroPaginas
        -boolean aberto
        +Livro(String titulo, Autor autor, Editora editora, int numeroPaginas)
        +getTitulo() String
        +setTitulo(String titulo) void
        +getAutor() Autor
        +setAutor(Autor autor) void
        +getEditora() Editora
        +setEditora(Editora editora) void
        +getNumeroPaginas() int
        +setNumeroPaginas(int numeroPaginas) void
        +isAberto() boolean
        +abrirLivro() void
        +fecharLivro() void
        +mostrarDetalhes() void
        +toString() String
    }
    class Autor {
        -String nome
        -String nacionalidade
        +Autor(String nome, String nacionalidade)
        +getNome() String
        +setNome(String nome) void
        +getNacionalidade() String
        +setNacionalidade(String nacionalidade) void
        +toString() String
    }
    class Editora {
        -String nome
        -String cidade
        +Editora(String nome, String cidade)
        +getNome() String
        +setNome(String nome) void
        +getCidade() String
        +setCidade(String cidade) void
        +toString() String
    }
    Livro "1" --> "1" Autor : escrito por
    Livro "1" --> "1" Editora : publicado por
```

## Diagrama de classes (PlantUML)

```plantuml
@startuml
class Livro {
  - titulo : String
  - autor : Autor
  - editora : Editora
  - numeroPaginas : int
  - aberto : boolean
  + Livro(titulo : String, autor : Autor, editora : Editora, numeroPaginas : int)
  + getTitulo() : String
  + setTitulo(titulo : String) : void
  + getAutor() : Autor
  + setAutor(autor : Autor) : void
  + getEditora() : Editora
  + setEditora(editora : Editora) : void
  + getNumeroPaginas() : int
  + setNumeroPaginas(numeroPaginas : int) : void
  + isAberto() : boolean
  + abrirLivro() : void
  + fecharLivro() : void
  + mostrarDetalhes() : void
  + toString() : String
}

class Autor {
  - nome : String
  - nacionalidade : String
  + Autor(nome : String, nacionalidade : String)
  + getNome() : String
  + setNome(nome : String) : void
  + getNacionalidade() : String
  + setNacionalidade(nacionalidade : String) : void
  + toString() : String
}

class Editora {
  - nome : String
  - cidade : String
  + Editora(nome : String, cidade : String)
  + getNome() : String
  + setNome(nome : String) : void
  + getCidade() : String
  + setCidade(cidade : String) : void
  + toString() : String
}

Livro "1" --> "1" Autor : escrito por
Livro "1" --> "1" Editora : publicado por
@enduml
```

## Relacionamentos

- `Livro` é escrito por um `Autor` (associação 1 para 1).
- `Livro` é publicado por uma `Editora` (associação 1 para 1).

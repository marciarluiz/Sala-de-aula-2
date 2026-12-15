# Diagrama UML — Atividade 18: Multiplicidade

Relacionamento `Usuario 1 -- 0..* Emprestimo`: um usuário pode ter 0 ou
vários empréstimos; cada empréstimo pertence a um único usuário.

## Diagrama em Mermaid

```mermaid
classDiagram
    class Usuario {
        -String nome
        -int codigo
        +Usuario(String nome, int codigo)
        +String getNome()
        +void setNome(String nome)
        +int getCodigo()
        +void setCodigo(int codigo)
        +void exibir()
    }
    class Emprestimo {
        -int codigo
        -String livro
        -Usuario usuario
        +Emprestimo(int codigo, String livro, Usuario usuario)
        +int getCodigo()
        +void setCodigo(int codigo)
        +String getLivro()
        +void setLivro(String livro)
        +Usuario getUsuario()
        +void setUsuario(Usuario usuario)
        +void exibir()
    }
    class Biblioteca {
        -String nome
        +Biblioteca(String nome)
        +String getNome()
        +void setNome(String nome)
        +void registrarEmprestimo(Emprestimo emprestimo)
    }
    Usuario "1" -- "0..*" Emprestimo : possui
    Biblioteca --> Emprestimo : registra
```

## Código PlantUML

```plantuml
@startuml
class Usuario {
  - nome : String
  - codigo : int
  + Usuario(nome : String, codigo : int)
  + getNome() : String
  + setNome(nome : String) : void
  + getCodigo() : int
  + setCodigo(codigo : int) : void
  + exibir() : void
}

class Emprestimo {
  - codigo : int
  - livro : String
  - usuario : Usuario
  + Emprestimo(codigo : int, livro : String, usuario : Usuario)
  + getCodigo() : int
  + setCodigo(codigo : int) : void
  + getLivro() : String
  + setLivro(livro : String) : void
  + getUsuario() : Usuario
  + setUsuario(usuario : Usuario) : void
  + exibir() : void
}

class Biblioteca {
  - nome : String
  + Biblioteca(nome : String)
  + getNome() : String
  + setNome(nome : String) : void
  + registrarEmprestimo(emprestimo : Emprestimo) : void
}

Usuario "1" -- "0..*" Emprestimo : possui
Biblioteca --> Emprestimo : registra
@enduml
```

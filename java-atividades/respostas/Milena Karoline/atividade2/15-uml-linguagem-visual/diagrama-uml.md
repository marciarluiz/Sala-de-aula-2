# Diagrama UML — Atividade 15: UML é uma linguagem visual

O diagrama documenta o sistema: `Sistema`, `Usuario` e `Tarefa`.

## Diagrama em Mermaid

```mermaid
classDiagram
    class Sistema {
        -String nome
        -String versao
        +Sistema(String nome, String versao)
        +String getNome()
        +void setNome(String nome)
        +String getVersao()
        +void setVersao(String versao)
        +void iniciar()
        +void exibirInformacoes()
    }
    class Usuario {
        -String nome
        -String email
        +Usuario(String nome, String email)
        +String getNome()
        +void setNome(String nome)
        +String getEmail()
        +void setEmail(String email)
        +void login()
    }
    class Tarefa {
        -String titulo
        -String descricao
        -boolean concluida
        +Tarefa(String titulo, String descricao)
        +String getTitulo()
        +void setTitulo(String titulo)
        +String getDescricao()
        +void setDescricao(String descricao)
        +boolean isConcluida()
        +void concluir()
        +void exibir()
    }
    Sistema "1" --> "1" Usuario : atende
    Usuario "1" --> "0..*" Tarefa : cria
```

## Código PlantUML

```plantuml
@startuml
class Sistema {
  - nome : String
  - versao : String
  + Sistema(nome : String, versao : String)
  + getNome() : String
  + setNome(nome : String) : void
  + getVersao() : String
  + setVersao(versao : String) : void
  + iniciar() : void
  + exibirInformacoes() : void
}

class Usuario {
  - nome : String
  - email : String
  + Usuario(nome : String, email : String)
  + getNome() : String
  + setNome(nome : String) : void
  + getEmail() : String
  + setEmail(email : String) : void
  + login() : void
}

class Tarefa {
  - titulo : String
  - descricao : String
  - concluida : boolean
  + Tarefa(titulo : String, descricao : String)
  + getTitulo() : String
  + setTitulo(titulo : String) : void
  + getDescricao() : String
  + setDescricao(descricao : String) : void
  + isConcluida() : boolean
  + concluir() : void
  + exibir() : void
}

Sistema "1" --> "1" Usuario : atende
Usuario "1" --> "0..*" Tarefa : cria
@enduml
```

# Diagrama UML — Atividade 16: Visibilidade na UML

`+` = público, `-` = privado, `#` = protegido. O `email` é `#` em `Pessoa` e
por isso `Aluno` pode usá-lo diretamente.

## Diagrama em Mermaid

```mermaid
classDiagram
    class Pessoa {
        -String nome
        #String email
        -int idade
        +Pessoa(String nome, String email, int idade)
        +String getNome()
        +void setNome(String nome)
        +String getEmail()
        +void setEmail(String email)
        +int getIdade()
        +void setIdade(int idade)
        +void apresentar()
    }
    class Aluno {
        -int matricula
        +Aluno(String nome, String email, int idade, int matricula)
        +int getMatricula()
        +void setMatricula(int matricula)
        +void mostrarEmailHerdado()
        +void apresentar()
    }
    class Escola {
        -String nome
        -String cidade
        +Escola(String nome, String cidade)
        +String getNome()
        +void setNome(String nome)
        +String getCidade()
        +void setCidade(String cidade)
        +void matricular(Aluno aluno)
    }
    Pessoa <|-- Aluno
    Escola --> Aluno : matricula
```

## Código PlantUML

```plantuml
@startuml
class Pessoa {
  - nome : String
  # email : String
  - idade : int
  + Pessoa(nome : String, email : String, idade : int)
  + getNome() : String
  + setNome(nome : String) : void
  + getEmail() : String
  + setEmail(email : String) : void
  + getIdade() : int
  + setIdade(idade : int) : void
  + apresentar() : void
}

class Aluno {
  - matricula : int
  + Aluno(nome : String, email : String, idade : int, matricula : int)
  + getMatricula() : int
  + setMatricula(matricula : int) : void
  + mostrarEmailHerdado() : void
  + apresentar() : void
}

class Escola {
  - nome : String
  - cidade : String
  + Escola(nome : String, cidade : String)
  + getNome() : String
  + setNome(nome : String) : void
  + getCidade() : String
  + setCidade(cidade : String) : void
  + matricular(aluno : Aluno) : void
}

Pessoa <|-- Aluno
Escola --> Aluno : matricula
@enduml
```

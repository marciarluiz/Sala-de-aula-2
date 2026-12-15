# Diagrama UML — Atividade 11: Classe como modelo

`Pessoa` é o modelo (classe) e `Aluno` e `Professor` herdam dela.

## Diagrama em Mermaid

```mermaid
classDiagram
    class Pessoa {
        -String nome
        -int idade
        +Pessoa(String nome, int idade)
        +String getNome()
        +void setNome(String nome)
        +int getIdade()
        +void setIdade(int idade)
        +void apresentar()
    }
    class Aluno {
        -String curso
        +Aluno(String nome, int idade, String curso)
        +String getCurso()
        +void setCurso(String curso)
        +void estudar()
        +void apresentar()
    }
    class Professor {
        -String disciplina
        +Professor(String nome, int idade, String disciplina)
        +String getDisciplina()
        +void setDisciplina(String disciplina)
        +void ensinar()
        +void apresentar()
    }
    Pessoa <|-- Aluno
    Pessoa <|-- Professor
```

## Código PlantUML

```plantuml
@startuml
class Pessoa {
  - nome : String
  - idade : int
  + Pessoa(nome : String, idade : int)
  + getNome() : String
  + setNome(nome : String) : void
  + getIdade() : int
  + setIdade(idade : int) : void
  + apresentar() : void
}

class Aluno {
  - curso : String
  + Aluno(nome : String, idade : int, curso : String)
  + getCurso() : String
  + setCurso(curso : String) : void
  + estudar() : void
  + apresentar() : void
}

class Professor {
  - disciplina : String
  + Professor(nome : String, idade : int, disciplina : String)
  + getDisciplina() : String
  + setDisciplina(disciplina : String) : void
  + ensinar() : void
  + apresentar() : void
}

Pessoa <|-- Aluno
Pessoa <|-- Professor
@enduml
```

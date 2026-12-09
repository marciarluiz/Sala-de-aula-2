# Diagrama UML — Atividade 13: Herança

`Professor` e `Aluno` herdam `nome` e `cpf` de `Pessoa`.

## Diagrama em Mermaid

```mermaid
classDiagram
    class Pessoa {
        -String nome
        -String cpf
        +Pessoa(String nome, String cpf)
        +String getNome()
        +void setNome(String nome)
        +String getCpf()
        +void setCpf(String cpf)
        +void apresentar()
    }
    class Professor {
        -String disciplina
        -double salario
        +Professor(String nome, String cpf, String disciplina, double salario)
        +String getDisciplina()
        +void setDisciplina(String disciplina)
        +double getSalario()
        +void setSalario(double salario)
        +void apresentar()
    }
    class Aluno {
        -int matricula
        -String curso
        +Aluno(String nome, String cpf, int matricula, String curso)
        +int getMatricula()
        +void setMatricula(int matricula)
        +String getCurso()
        +void setCurso(String curso)
        +void apresentar()
    }
    Pessoa <|-- Professor
    Pessoa <|-- Aluno
```

## Código PlantUML

```plantuml
@startuml
class Pessoa {
  - nome : String
  - cpf : String
  + Pessoa(nome : String, cpf : String)
  + getNome() : String
  + setNome(nome : String) : void
  + getCpf() : String
  + setCpf(cpf : String) : void
  + apresentar() : void
}

class Professor {
  - disciplina : String
  - salario : double
  + Professor(nome : String, cpf : String, disciplina : String, salario : double)
  + getDisciplina() : String
  + setDisciplina(disciplina : String) : void
  + getSalario() : double
  + setSalario(salario : double) : void
  + apresentar() : void
}

class Aluno {
  - matricula : int
  - curso : String
  + Aluno(nome : String, cpf : String, matricula : int, curso : String)
  + getMatricula() : int
  + setMatricula(matricula : int) : void
  + getCurso() : String
  + setCurso(curso : String) : void
  + apresentar() : void
}

Pessoa <|-- Professor
Pessoa <|-- Aluno
@enduml
```

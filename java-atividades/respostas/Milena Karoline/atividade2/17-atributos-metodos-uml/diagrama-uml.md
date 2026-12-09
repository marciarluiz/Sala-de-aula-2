# Diagrama UML — Atividade 17: Atributos e métodos na UML

`Aluno` reproduz exatamente o diagrama do enunciado: `-nome:String`,
`-matricula:int`, `+getNome():String` e `+estudar():void`.

## Diagrama em Mermaid

```mermaid
classDiagram
    class Aluno {
        -String nome
        -int matricula
        +Aluno(String nome, int matricula)
        +String getNome()
        +void setNome(String nome)
        +int getMatricula()
        +void setMatricula(int matricula)
        +void estudar()
    }
    class Curso {
        -String nome
        -int cargaHoraria
        +Curso(String nome, int cargaHoraria)
        +String getNome()
        +void setNome(String nome)
        +int getCargaHoraria()
        +void setCargaHoraria(int cargaHoraria)
        +void exibir()
    }
    class Matricula {
        -int numero
        -Aluno aluno
        -Curso curso
        +Matricula(int numero, Aluno aluno, Curso curso)
        +int getNumero()
        +void setNumero(int numero)
        +Aluno getAluno()
        +void setAluno(Aluno aluno)
        +Curso getCurso()
        +void setCurso(Curso curso)
        +void confirmar()
    }
    Matricula "1" --> "1" Aluno : refere-se a
    Matricula "1" --> "1" Curso : refere-se a
```

## Código PlantUML

```plantuml
@startuml
class Aluno {
  - nome : String
  - matricula : int
  + Aluno(nome : String, matricula : int)
  + getNome() : String
  + setNome(nome : String) : void
  + getMatricula() : int
  + setMatricula(matricula : int) : void
  + estudar() : void
}

class Curso {
  - nome : String
  - cargaHoraria : int
  + Curso(nome : String, cargaHoraria : int)
  + getNome() : String
  + setNome(nome : String) : void
  + getCargaHoraria() : int
  + setCargaHoraria(cargaHoraria : int) : void
  + exibir() : void
}

class Matricula {
  - numero : int
  - aluno : Aluno
  - curso : Curso
  + Matricula(numero : int, aluno : Aluno, curso : Curso)
  + getNumero() : int
  + setNumero(numero : int) : void
  + getAluno() : Aluno
  + setAluno(aluno : Aluno) : void
  + getCurso() : Curso
  + setCurso(curso : Curso) : void
  + confirmar() : void
}

Matricula "1" --> "1" Aluno : refere-se a
Matricula "1" --> "1" Curso : refere-se a
@enduml
```

# Diagrama UML - Alunos e Notas

## Diagrama de classes (Mermaid)

```mermaid
classDiagram
class Aluno {
  -String nome
  -double nota1
  -double nota2
  +Aluno(String nome, double nota1, double nota2)
  +getNome() String
  +setNome(String nome) void
  +getNota1() double
  +setNota1(double nota1) void
  +getNota2() double
  +setNota2(double nota2) void
  +calcularMedia() double
  +exibirResultado() void
}
class Disciplina {
  -String nome
  -String professor
  +Disciplina(String nome, String professor)
  +getNome() String
  +setNome(String nome) void
  +getProfessor() String
  +setProfessor(String professor) void
  +exibirDados() void
}
class Boletim {
  -Aluno aluno
  -Disciplina disciplina
  +Boletim(Aluno aluno, Disciplina disciplina)
  +getAluno() Aluno
  +setAluno(Aluno aluno) void
  +getDisciplina() Disciplina
  +setDisciplina(Disciplina disciplina) void
  +exibirBoletim() void
}
class Main {
  +main(String[] args) void
}
Boletim "1" --> "1" Aluno : registra
Boletim "1" --> "1" Disciplina : refere-se a
Main ..> Aluno : usa
Main ..> Disciplina : usa
Main ..> Boletim : usa
```

## Diagrama de classes (PlantUML)

```plantuml
@startuml
class Aluno {
  - nome : String
  - nota1 : double
  - nota2 : double
  + Aluno(nome : String, nota1 : double, nota2 : double)
  + getNome() : String
  + setNome(nome : String) : void
  + getNota1() : double
  + setNota1(nota1 : double) : void
  + getNota2() : double
  + setNota2(nota2 : double) : void
  + calcularMedia() : double
  + exibirResultado() : void
}
class Disciplina {
  - nome : String
  - professor : String
  + Disciplina(nome : String, professor : String)
  + getNome() : String
  + setNome(nome : String) : void
  + getProfessor() : String
  + setProfessor(professor : String) : void
  + exibirDados() : void
}
class Boletim {
  - aluno : Aluno
  - disciplina : Disciplina
  + Boletim(aluno : Aluno, disciplina : Disciplina)
  + getAluno() : Aluno
  + setAluno(aluno : Aluno) : void
  + getDisciplina() : Disciplina
  + setDisciplina(disciplina : Disciplina) : void
  + exibirBoletim() : void
}
class Main {
  + main(args : String[]) : void
}
Boletim "1" --> "1" Aluno : registra
Boletim "1" --> "1" Disciplina : refere-se a
Main ..> Aluno : usa
Main ..> Disciplina : usa
Main ..> Boletim : usa
@enduml
```

# Diagrama UML - Cadastro de Alunos

## Diagrama de classes (Mermaid)

```mermaid
classDiagram
class Aluno {
  -String nome
  -int idade
  -String curso
  -String matricula
  +Aluno(String nome, int idade, String curso, String matricula)
  +getNome() String
  +setNome(String nome) void
  +getIdade() int
  +setIdade(int idade) void
  +getCurso() String
  +setCurso(String curso) void
  +getMatricula() String
  +setMatricula(String matricula) void
  +exibirDados() void
}
class Curso {
  -String nome
  -String codigo
  -int cargaHoraria
  +Curso(String nome, String codigo, int cargaHoraria)
  +getNome() String
  +setNome(String nome) void
  +getCodigo() String
  +setCodigo(String codigo) void
  +getCargaHoraria() int
  +setCargaHoraria(int cargaHoraria) void
  +exibirDados() void
}
class Matricula {
  -String numero
  -String dataMatricula
  -Aluno aluno
  +Matricula(String numero, String dataMatricula, Aluno aluno)
  +getNumero() String
  +setNumero(String numero) void
  +getDataMatricula() String
  +setDataMatricula(String dataMatricula) void
  +getAluno() Aluno
  +setAluno(Aluno aluno) void
  +exibirDados() void
}
class Main {
  +main(String[] args) void
}
Aluno "1" --> "1" Curso : cursa
Matricula "1" --> "1" Aluno : pertence a
Main ..> Aluno : usa
Main ..> Curso : usa
Main ..> Matricula : usa
```

## Diagrama de classes (PlantUML)

```plantuml
@startuml
class Aluno {
  - nome : String
  - idade : int
  - curso : String
  - matricula : String
  + Aluno(nome : String, idade : int, curso : String, matricula : String)
  + getNome() : String
  + setNome(nome : String) : void
  + getIdade() : int
  + setIdade(idade : int) : void
  + getCurso() : String
  + setCurso(curso : String) : void
  + getMatricula() : String
  + setMatricula(matricula : String) : void
  + exibirDados() : void
}
class Curso {
  - nome : String
  - codigo : String
  - cargaHoraria : int
  + Curso(nome : String, codigo : String, cargaHoraria : int)
  + getNome() : String
  + setNome(nome : String) : void
  + getCodigo() : String
  + setCodigo(codigo : String) : void
  + getCargaHoraria() : int
  + setCargaHoraria(cargaHoraria : int) : void
  + exibirDados() : void
}
class Matricula {
  - numero : String
  - dataMatricula : String
  - aluno : Aluno
  + Matricula(numero : String, dataMatricula : String, aluno : Aluno)
  + getNumero() : String
  + setNumero(numero : String) : void
  + getDataMatricula() : String
  + setDataMatricula(dataMatricula : String) : void
  + getAluno() : Aluno
  + setAluno(aluno : Aluno) : void
  + exibirDados() : void
}
class Main {
  + main(args : String[]) : void
}
Aluno "1" --> "1" Curso : cursa
Matricula "1" --> "1" Aluno : pertence a
Main ..> Aluno : usa
Main ..> Curso : usa
Main ..> Matricula : usa
@enduml
```

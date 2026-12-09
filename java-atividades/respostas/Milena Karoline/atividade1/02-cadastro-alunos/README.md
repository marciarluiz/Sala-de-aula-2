# Atividade 02 - Cadastro de Alunos

## Enunciado resumido
Criar uma classe `Aluno` com os atributos `nome`, `idade`, `curso` e `matricula`,
e o metodo `exibirDados`. Classes de apoio: `Curso` (curso do aluno) e `Matricula`
(registro de matricula do aluno).

## Classes
- `Aluno` - nome, idade, curso, matricula; exibirDados
- `Curso` - nome, codigo, cargaHoraria; exibirDados
- `Matricula` - numero, dataMatricula, aluno; exibirDados
- `Main` - cadastra e exibe 3 alunos

## Como compilar e rodar
```bash
cd src
javac *.java
java Main
```

## Saida esperada
```
Nome: Ana Silva
Idade: 20
Curso: Engenharia
Matricula: 2026001

Nome: Bruno Santos
Idade: 22
Curso: Medicina
Matricula: 2026002

Nome: Carla Souza
Idade: 19
Curso: Direito
Matricula: 2026003
```

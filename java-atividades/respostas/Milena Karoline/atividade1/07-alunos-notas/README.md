# Atividade 07 - Alunos e Notas

## Enunciado resumido
Criar uma classe `Aluno` com os atributos `nome`, `nota1` e `nota2`,
e os metodos `calcularMedia` e `exibirResultado`. O aluno esta aprovado
quando a media e maior ou igual a 7. Classes de apoio: `Disciplina`
(disciplina cursada) e `Boletim` (boletim do aluno na disciplina).

## Classes
- `Aluno` - nome, nota1, nota2; calcularMedia, exibirResultado
- `Disciplina` - nome, professor; exibirDados
- `Boletim` - aluno, disciplina; exibirBoletim
- `Main` - cadastra 2 alunos: um aprovado e um reprovado

## Como compilar e rodar
```bash
cd src
javac *.java
java Main
```

## Saida esperada
```
Boletim - Disciplina: Matematica
Nome: Pedro Silva
Nota 1: 8.0
Nota 2: 7.0
Media: 7.5
Situacao: Aprovado
Boletim - Disciplina: Matematica
Nome: Maria Souza
Nota 1: 5.0
Nota 2: 6.0
Media: 5.5
Situacao: Reprovado
```

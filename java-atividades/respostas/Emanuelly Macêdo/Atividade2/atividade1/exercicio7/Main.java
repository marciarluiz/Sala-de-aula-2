package atividade1.exercicio7;

public class Main {
    public static void main(String[] args) {

        alunoNota aluno1 = new alunoNota();
        alunoNota aluno2 = new alunoNota();

        aluno1.nome = "Maria";
        aluno1.nota1 = 8;
        aluno1.nota2 = 9;

        aluno2.nome = "Pedro";
        aluno2.nota1 = 5;
        aluno2.nota2 = 6;

        aluno1.exibirResultado();
        aluno2.exibirResultado();
    }
}


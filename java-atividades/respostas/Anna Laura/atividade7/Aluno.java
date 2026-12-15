package atividade7;

public class Aluno {

    String nome;
    double nota1;
    double nota2;

    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    public void exibirResultado() {
        double media = calcularMedia();

        System.out.println("Nome: " + nome);
        System.out.println("Média: " + media);

        if (media >= 7) {
            System.out.println("Situação: Aprovado");
        } else {
            System.out.println("Situação: Reprovado");
        }
    }

    public static void main(String[] args) {

        Aluno aluno1 = new Aluno();
        aluno1.nome = "Maria";
        aluno1.nota1 = 8;
        aluno1.nota2 = 9;

        Aluno aluno2 = new Aluno();
        aluno2.nome = "João";
        aluno2.nota1 = 5;
        aluno2.nota2 = 6;

        aluno1.exibirResultado();
        System.out.println();

        aluno2.exibirResultado();
    }
}
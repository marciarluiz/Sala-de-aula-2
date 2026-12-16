package atividade07;

public class Aluno {
    String nome;
    double nota1;
    double nota2;

    double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    void exibirResultado() {
        double media = calcularMedia();
        String situacao = media >= 7.0 ? "Aprovado" : "Reprovado";
        System.out.println("Aluno: " + nome);
        System.out.printf("Média: %.1f%n", media);
        System.out.println("Situação: " + situacao);
        System.out.println("--------------------");
    }
}

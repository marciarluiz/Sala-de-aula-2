package atividade07;

public class Aluno {
    private String nome;
    private double nota1;
    private double nota2;

    public Aluno(String nome, double nota1, double nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    public void exibirResultado() {
        double media = calcularMedia();
        String situacao = media >= 7.0 ? "Aprovado" : "Reprovado";

        System.out.println("Aluno: " + nome);
        System.out.printf("Média: %.1f%n", media);
        System.out.println("Situação: " + situacao);
        System.out.println("-----");
    }
}

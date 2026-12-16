package alunosNotas;

public class Aluno {
    public String nome;
    public double nota1;
    public double nota2;

    public Aluno(
            String nome,
            double nota1,
            double nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    public void exibirResultado() {
        System.out.println("\n=== Dados do aluno ===");
        System.out.println("Nome: " + nome);
        System.out.printf("Média: " + "%.1f%n", calcularMedia());
        System.out.println("Situação: " + (calcularMedia() >= 7 ? "Aprovado" : "Reprovado"));
    }
}

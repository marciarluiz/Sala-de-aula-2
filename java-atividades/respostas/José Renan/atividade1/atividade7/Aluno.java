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
        return (nota1 + nota2) / 2.0;
    }

    public void exibirResultado() {
        double media = calcularMedia();
        System.out.printf("%s: notas %.1f e %.1f | média %.1f | %s%n",
                nome, nota1, nota2, media, media >= 7.0 ? "aprovado(a)" : "reprovado(a)");
    }
}

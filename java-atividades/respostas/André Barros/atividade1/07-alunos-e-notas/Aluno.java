public class Aluno {
    private String nome;
    private double nota1, nota2;
    public Aluno(String nome, double nota1, double nota2) { this.nome = nome; this.nota1 = nota1; this.nota2 = nota2; }
    public double calcularMedia() { return (nota1 + nota2) / 2.0; }
    public void exibirResultado() {
        double media = calcularMedia();
        System.out.printf("%s — média %.1f: %s%n", nome, media, media >= 7 ? "aprovado" : "reprovado");
    }
    public static void main(String[] args) {
        Aluno a1 = new Aluno("Marina", 8.0, 7.5);
        Aluno a2 = new Aluno("Rafael", 6.0, 6.5);
        a1.exibirResultado(); a2.exibirResultado();
    }
}

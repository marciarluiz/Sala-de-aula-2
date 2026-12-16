public class Aluno {

    // Atributos
    private String nome;
    private double nota1;
    private double nota2;

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        if (nota1 >= 0 && nota1 <= 10) {
            this.nota1 = nota1;
        } else {
            System.out.println("Nota 1 inválida. Use valores de 0 a 10.");
        }
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        if (nota2 >= 0 && nota2 <= 10) {
            this.nota2 = nota2;
        } else {
            System.out.println("Nota 2 inválida. Use valores de 0 a 10.");
        }
    }

    // Métodos
    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    public void exibirResultado() {
        double media = calcularMedia();
        String situacao = media >= 7.0 ? "Aprovado" : "Reprovado";

        System.out.println("Aluno: " + nome);
        System.out.printf("Nota 1: %.1f%n", nota1);
        System.out.printf("Nota 2: %.1f%n", nota2);
        System.out.printf("Média: %.1f%n", media);
        System.out.println("Situação: " + situacao);
    }

    // Método main
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Ana Souza");
        aluno1.setNota1(8.5);
        aluno1.setNota2(7.0);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Carlos Lima");
        aluno2.setNota1(5.0);
        aluno2.setNota2(6.5);

        System.out.println("=== Resultado dos Alunos ===\n");

        aluno1.exibirResultado();
        System.out.println();

        aluno2.exibirResultado();
    }
}

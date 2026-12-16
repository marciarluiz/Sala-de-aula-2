package Aluno;
public class Aluno {

    // Atributos
    String nome;
    double nota1;
    double nota2;

    // Construtor
    public Aluno() {
        this.nome = " ";
        this.nota1 = 0.0;
        this.nota2 = 0.0;
    }

    // Método calcularMedia
    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    // Método exibirResultado
    public void exibirResultado() {

        System.out.println("Nome: " + nome);
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Média: " + calcularMedia());

        if (calcularMedia() >= 7.0) {
            System.out.println("Situação: Aprovado!");
        } else {
            System.out.println("Situação: Reprovado!");
        }
    }
}

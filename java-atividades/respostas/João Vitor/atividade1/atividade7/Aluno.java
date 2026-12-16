// Atividade 7 - média de duas notas; aprovado com média a partir de 7.0
public class Aluno {
    String nome;
    double nota1;
    double nota2;

    Aluno(String nome, double nota1, double nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    double calcularMedia() {
        return (nota1 + nota2) / 2.0;
    }

    void exibirResultado() {
        double media = calcularMedia();
        String situacao = media >= 7.0 ? "APROVADO" : "REPROVADO";
        System.out.printf("%s: notas %.1f e %.1f -> média %.2f (%s)%n",
                nome, nota1, nota2, media, situacao);
    }
}

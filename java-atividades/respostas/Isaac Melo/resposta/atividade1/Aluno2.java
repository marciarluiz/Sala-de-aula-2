public class Aluno2 {
    String nome;
    double nota1;
    double nota2;

    public Aluno2() {
    }

    double calcularMedia() {
        return (this.nota1 + this.nota2) / (double)2.0F;
    }

    void exibirResultado() {
        double media = this.calcularMedia();
        String situacao;
        if (media >= (double)7.0F) {
            situacao = "Aprovado";
        } else {
            situacao = "Reprovado";
        }

        System.out.println(this.nome + " - média: " + media + " - situação: " + situacao);
    }

    public static void main(String[] args) {
        Aluno2 aluno1 = new Aluno2();
        aluno1.nome = "Isaac";
        aluno1.nota1 = (double)8.0F;
        aluno1.nota2 = (double)7.5F;
        Aluno2 aluno2 = new Aluno2();
        aluno2.nome = "Ana";
        aluno2.nota1 = (double)5.0F;
        aluno2.nota2 = (double)6.5F;
        aluno1.exibirResultado();
        aluno2.exibirResultado();
    }
}

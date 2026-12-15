
class Aluno {
    String nome;
    double nota1;
    double nota2;

    double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    void exibirResultado() {
        System.out.println("Aluno: " + nome);
        System.out.println("Media: " + calcularMedia());

        if (calcularMedia() >= 7) {
            System.out.println("Aprovado!");
        } else {
            System.out.println("Reprovado!");
        }

        System.out.println("----------------");
    }
}

public class Atividade7 {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Joao";
        aluno1.nota1 = 8;
        aluno1.nota2 = 7;

        Aluno aluno2 = new Aluno();
        aluno2.nome = "Maria";
        aluno2.nota1 = 5;
        aluno2.nota2 = 6;

        aluno1.exibirResultado();
        aluno2.exibirResultado();
    }
}

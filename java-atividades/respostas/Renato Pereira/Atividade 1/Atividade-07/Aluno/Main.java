package Aluno;
public class Main {

    public static void main(String[] args) {

        // Criando os objetos
        Aluno aluno1 = new Aluno();
        Aluno aluno2 = new Aluno();

        // Informações do primeiro aluno
        aluno1.nome = "Maria";
        aluno1.nota1 = 8.0;
        aluno1.nota2 = 9.0;

        // Informações do segundo aluno
        aluno2.nome = "João";
        aluno2.nota1 = 5.0;
        aluno2.nota2 = 6.0;

        // Exibindo resultado do primeiro aluno
        System.out.println("=== ALUNO 1 ===");
        aluno1.exibirResultado();

        System.out.println("------------------------");

        // Exibindo resultado do segundo aluno
        System.out.println("=== ALUNO 2 ===");
        aluno2.exibirResultado();
    }
}

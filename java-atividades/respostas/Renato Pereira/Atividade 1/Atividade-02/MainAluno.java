package Aluno;
public class MainAluno {

    public static void main(String[] args) {

        // Criando os objetos
        Aluno aluno1 = new Aluno();
        Aluno aluno2 = new Aluno();
        Aluno aluno3 = new Aluno();

        // Primeiro aluno
        aluno1.nome = "Maria";
        aluno1.idade = 20;
        aluno1.curso = "Informática";
        aluno1.matricula = 1001;

        // Segundo aluno
        aluno2.nome = "João";
        aluno2.idade = 22;
        aluno2.curso = "Engenharia";
        aluno2.matricula = 1002;

        // Terceiro aluno
        aluno3.nome = "Pedro";
        aluno3.idade = 19;
        aluno3.curso = "Administração";
        aluno3.matricula = 1003;

        // Exibindo os dados
        System.out.println("=== ALUNO 1 ===");
        aluno1.exibirDados();

        System.out.println("\n=== ALUNO 2 ===");
        aluno2.exibirDados();

        System.out.println("\n=== ALUNO 3 ===");
        aluno3.exibirDados();
    }
}

package atividade02;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Ana Souza", 20, "Análise e Desenvolvimento de Sistemas", "2026001");
        Aluno aluno2 = new Aluno("Bruno Lima", 22, "Engenharia de Software", "2026002");
        Aluno aluno3 = new Aluno("Carla Mendes", 19, "Ciência da Computação", "2026003");

        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();
    }
}

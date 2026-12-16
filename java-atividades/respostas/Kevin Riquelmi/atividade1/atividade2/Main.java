public class Main {
    public static void main(String[] args) {

        // Criando três objetos da classe Aluno
        Aluno aluno1 = new Aluno("Kevin Riquelmi", 20, "Análise e Desenvolvimento de Sistemas", "2026001");
        Aluno aluno2 = new Aluno("Ana Souza", 19, "Análise e Desenvolvimento de Sistemas", "2026002");
        Aluno aluno3 = new Aluno("Carlos Silva", 22, "Análise e Desenvolvimento de Sistemas", "2026003");

        // Exibindo os dados dos três alunos
        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();
    }
}

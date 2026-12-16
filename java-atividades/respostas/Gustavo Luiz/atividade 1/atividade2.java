public class Aluno {
    // Atributos da classe (incluindo o do desafio: matricula)
    String nome;
    int idade;
    String curso;
    String matricula;

    // Método para exibir os dados do aluno
    public void exibirDados() {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Curso: " + curso);
        System.out.println("-----------------------------------");
    }

    // Método principal (main) para executar o programa
    public static void main(String[] args) {
        // 1 e 2. Criando três objetos e atribuindo informações diferentes a cada um
        Aluno aluno1 = new Aluno();
        aluno1.matricula = "2026001";
        aluno1.nome = "Carlos Silva";
        aluno1.idade = 20;
        aluno1.curso = "Engenharia de Software";

        Aluno aluno2 = new Aluno();
        aluno2.matricula = "2026002";
        aluno2.nome = "Mariana Oliveira";
        aluno2.idade = 22;
        aluno2.curso = "Ciência da Computação";

        Aluno aluno3 = new Aluno();
        aluno3.matricula = "2026003";
        aluno3.nome = "Lucas Santos";
        aluno3.idade = 19;
        aluno3.curso = "Sistemas de Informação";

        // 3 e 4. Exibindo os dados dos três alunos no terminal utilizando o método
        System.out.println("=== RELATÓRIO DE ALUNOS CADASTRADOS ===");
        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();
    }
}
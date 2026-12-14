public class Aluno {
    String nome;
    int idade;
    String curso;
    String matricula;

    void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Curso: " + curso);
        System.out.println("Matricula: " + matricula);
        System.out.println("--------------------");
    }

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Débora";
        aluno1.idade = 19;
        aluno1.curso = "Analise e Desenvolvimento de Sistemas";
        aluno1.matricula = "2026001";

        Aluno aluno2 = new Aluno();
        aluno2.nome = "Pedro";
        aluno2.idade = 20;
        aluno2.curso = "Ciencia da Computacao";
        aluno2.matricula = "2026002";

        Aluno aluno3 = new Aluno();
        aluno3.nome = "Maria";
        aluno3.idade = 18;
        aluno3.curso = "Ciencia de Dados";
        aluno3.matricula = "2026003";

        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();
    }
}
    

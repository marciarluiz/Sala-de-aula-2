// Classe Aluno
public class Aluno {

    // Atributos
    String nome;
    int idade;
    String curso;
    String matricula;

    // Construtor
    Aluno(String nome, int idade, String curso, String matricula) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matricula = matricula;
    }

    // Método para exibir os dados do aluno
    void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Curso: " + curso);
        System.out.println("Matrícula: " + matricula);
        System.out.println("--------------------");
    }
}

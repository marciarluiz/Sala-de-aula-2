package Aluno;
public class Aluno {

    // Atributos
    String nome;
    int idade;
    String curso;
    int matricula;

    // Construtor
    public Aluno() {
        this.nome = "Maria";
        this.idade = 20;
        this.curso = "Informática";
        this.matricula = 1001;
    }

    // Método exibirDados
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Curso: " + curso);
        System.out.println("Matrícula: " + matricula);
    }
}


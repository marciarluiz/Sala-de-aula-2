// Atividade 2 - cadastro simples de alunos
public class Aluno {
    String nome;
    int idade;
    String curso;
    String matricula;

    Aluno(String nome, int idade, String curso, String matricula) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matricula = matricula;
    }

    void exibirDados() {
        System.out.println("Aluno(a): " + nome + " (" + idade + " anos)");
        System.out.println("Curso matriculado: " + curso);
        System.out.println("Matrícula nº " + matricula);
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
    }
}

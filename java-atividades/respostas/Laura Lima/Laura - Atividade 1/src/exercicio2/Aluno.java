package exercicio2;
public class Aluno {
    String nome;
    int idade;
    String curso;
    String matricula; 

    public void exibirDados() {
        System.out.println("Matrícula: " + matricula + " | Nome: " + nome + " | Idade: " + idade + " | Curso: " + curso);
    }
}
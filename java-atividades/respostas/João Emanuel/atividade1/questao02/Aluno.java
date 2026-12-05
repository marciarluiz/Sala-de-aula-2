public class Aluno {
    private String nome;
    private int idade;
    private String curso;
    private String matricula;

    public Aluno(String nome, int idade, String curso, String matricula) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matricula = matricula;
    }

    public void exibirDados() { System.out.println("nome: " + nome + " | " + "idade: " + idade + " | " + "curso: " + curso + " | " + "matricula: " + matricula); }
}

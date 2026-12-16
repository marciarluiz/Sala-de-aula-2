public class Aluno {
    String nome;
    int idade;
    String curso;
    String matricula; // desafio

    public Aluno(String nome, int idade, String curso, String matricula) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matricula = matricula;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome + " | Idade: " + idade
                + " | Curso: " + curso + " | Matrícula: " + matricula);
    }

    public static void main(String[] args) {
        Aluno a1 = new Aluno("Ana", 19, "Ciência da Computação", "2024001");
        Aluno a2 = new Aluno("Bruno", 21, "Sistemas de Informação", "2024002");
        Aluno a3 = new Aluno("Carla", 20, "Engenharia de Software", "2024003");

        a1.exibirDados();
        a2.exibirDados();
        a3.exibirDados();
    }
}

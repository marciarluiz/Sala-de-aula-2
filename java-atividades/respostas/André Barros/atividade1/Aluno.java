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

    public void exibirDados() {
        System.out.printf("%s, %d anos, %s — matrícula %s%n", nome, idade, curso, matricula);
    }

    public static void main(String[] args) {
        Aluno a1 = new Aluno("Ana", 19, "Informática", "2026001");
        Aluno a2 = new Aluno("Bruno", 21, "Administração", "2026002");
        Aluno a3 = new Aluno("Carla", 20, "Informática", "2026003");
        a1.exibirDados(); a2.exibirDados(); a3.exibirDados();
    }
}

public class Aluno {

    // Atributos
    private String nome;
    private int idade;
    private String curso;
    private int matricula; // Desafio

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    // Método para exibir os dados
    public void exibirDados() {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Curso: " + curso);
    }

    // Método main
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Edylson Diniz");
        aluno1.setIdade(20);
        aluno1.setCurso("Ciência da Computação");
        aluno1.setMatricula(2024001);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Renato Pereira");
        aluno2.setIdade(22);
        aluno2.setCurso("Engenharia Elétrica");
        aluno2.setMatricula(2024002);

        Aluno aluno3 = new Aluno();
        aluno3.setNome("Victor moura");
        aluno3.setIdade(19);
        aluno3.setCurso("Ed.Fisica");
        aluno3.setMatricula(2024003);

        System.out.println("=== Cadastro de Alunos ===\n");

        aluno1.exibirDados();
        System.out.println();

        aluno2.exibirDados();
        System.out.println();

        aluno3.exibirDados();
    }
}

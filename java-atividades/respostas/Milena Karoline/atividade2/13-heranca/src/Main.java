public class Main {
    public static void main(String[] args) {
        // Professor e Aluno herdam nome e cpf de Pessoa (extends + super).
        Professor professor = new Professor("Carlos", "111.222.333-44", "Programacao", 5000.0);
        Aluno aluno = new Aluno("Ana", "555.666.777-88", 202601, "Informatica");

        professor.apresentar();
        aluno.apresentar();
    }
}

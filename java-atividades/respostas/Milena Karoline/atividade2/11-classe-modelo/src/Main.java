public class Main {
    public static void main(String[] args) {
        // A classe Pessoa e o modelo; Aluno e Professor sao objetos criados a partir dela.
        Aluno aluno = new Aluno("Ana", 20, "Informatica");
        Professor professor = new Professor("Carlos", 45, "Programacao");

        aluno.apresentar();
        aluno.estudar();

        professor.apresentar();
        professor.ensinar();
    }
}

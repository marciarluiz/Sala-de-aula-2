public class Main {
    public static void main(String[] args) {
        // Aluno: atributos privados (-nome, -matricula) e metodos publicos
        // (+getNome, +estudar), como mostra o diagrama UML.
        Aluno aluno = new Aluno("Ana", 202601);
        Curso curso = new Curso("Informatica", 120);
        Matricula matricula = new Matricula(1, aluno, curso);

        aluno.estudar();
        curso.exibir();
        matricula.confirmar();
    }
}

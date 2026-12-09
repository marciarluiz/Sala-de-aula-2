public class Main {
    public static void main(String[] args) {
        // + publico, - privado, # protegido.
        // O e-mail e protected: Aluno herda e usa diretamente.
        Aluno aluno = new Aluno("Ana", "ana@email.com", 20, 202601);
        Escola escola = new Escola("Escola Modelo", "Campina Grande");

        aluno.apresentar();
        aluno.mostrarEmailHerdado();
        escola.matricular(aluno);
    }
}

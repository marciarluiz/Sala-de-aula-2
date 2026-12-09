public class Main {
    public static void main(String[] args) {
        Disciplina matematica = new Disciplina("Matematica", "Carlos Almeida");
        Aluno aluno1 = new Aluno("Pedro Silva", 8.0, 7.0);
        Aluno aluno2 = new Aluno("Maria Souza", 5.0, 6.0);
        Boletim boletim1 = new Boletim(aluno1, matematica);
        Boletim boletim2 = new Boletim(aluno2, matematica);

        boletim1.exibirBoletim();
        boletim2.exibirBoletim();
    }
}

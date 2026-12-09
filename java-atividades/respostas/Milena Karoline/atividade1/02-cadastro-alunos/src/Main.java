public class Main {
    public static void main(String[] args) {
        Curso engenharia = new Curso("Engenharia", "ENG01", 3600);
        Curso medicina = new Curso("Medicina", "MED01", 7200);
        Curso direito = new Curso("Direito", "DIR01", 3600);

        Aluno aluno1 = new Aluno("Ana Silva", 20, engenharia.getNome(), "2026001");
        Aluno aluno2 = new Aluno("Bruno Santos", 22, medicina.getNome(), "2026002");
        Aluno aluno3 = new Aluno("Carla Souza", 19, direito.getNome(), "2026003");

        Matricula matricula1 = new Matricula("2026001", "08/12/2026", aluno1);
        Matricula matricula2 = new Matricula("2026002", "08/12/2026", aluno2);
        Matricula matricula3 = new Matricula("2026003", "08/12/2026", aluno3);

        aluno1.exibirDados();
        System.out.println();
        aluno2.exibirDados();
        System.out.println();
        aluno3.exibirDados();
    }
}

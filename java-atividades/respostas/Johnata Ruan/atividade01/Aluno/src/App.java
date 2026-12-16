public class App {
    public static void main(String[] args) throws Exception {
        
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Johnata";
        aluno1.idade = 21;
        aluno1.curso = "ADS";
        aluno1.matricula = 123;

        Aluno aluno2 = new Aluno();
        aluno2.nome = "Jefferson";
        aluno2.idade = 24;
        aluno2.curso = "ADS";
        aluno2.matricula = 583;

        Aluno aluno3 = new Aluno();
        aluno3.nome = "Thiago";
        aluno3.idade = 27;
        aluno3.curso = "Medicina";
        aluno3.matricula = 78969;

        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();
    }
}

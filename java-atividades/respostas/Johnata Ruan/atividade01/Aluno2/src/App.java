public class App {
    public static void main(String[] args) throws Exception {
        Aluno2 aluno1 = new Aluno2();
        Aluno2 aluno2 = new Aluno2();

        aluno1.nome = "Johnata";
        aluno1.nota1 = 10;
        aluno1.nota2 = 9;

        aluno2.nome = "Teresa";
        aluno2.nota1 = 6;
        aluno2.nota2 = 5;

        aluno1.calcularMedia();
        aluno1.exibirResultado();

        aluno2.calcularMedia();
        aluno2.exibirResultado();
    }
}

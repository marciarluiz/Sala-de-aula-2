public class Main {
    public static void main(String[] args) {
        Aluno joaoVitor = new Aluno("João Vitor Pereira Maciel", 6.5, 8.0);
        Aluno beatriz = new Aluno("Beatriz Costa", 9.5, 7.0);
        Aluno rafael = new Aluno("Rafael Almeida", 3.5, 5.5);

        System.out.println("Resultado final da turma:");
        joaoVitor.exibirResultado();
        beatriz.exibirResultado();
        rafael.exibirResultado();
    }
}

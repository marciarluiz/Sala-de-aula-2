package alunosNotas;

public class Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno("Guilherme", 9.7, 8.1);
        Aluno a2 = new Aluno("João", 6.1, 7);

        a1.calcularMedia();
        a2.calcularMedia();

        a1.exibirResultado();
        a2.exibirResultado();
    }
}

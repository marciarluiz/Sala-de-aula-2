package cadastroAlunos;

public class Main {
    public static void main(String[] args) {
        CadastrarAlunos ca1 = new CadastrarAlunos("Guilherme", 90878, 18, "ADS");
        CadastrarAlunos ca2 = new CadastrarAlunos("João", 7868, 16, "Ciencia da computação");
        CadastrarAlunos ca3 = new CadastrarAlunos("Pedro", 9076, 21, "Engenharia");

        ca1.exibirDados();
        ca2.exibirDados();
        ca3.exibirDados();
    }
}

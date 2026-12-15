package Atividade2.Exercicio5;

public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente =
                new ContaCorrente("Ana", 1000, 5);

        ContaPoupança poupanca =
                new ContaPoupança("Carlos", 1000, 2);

        corrente.depositar(200);
        corrente.sacar(100);
        corrente.exibirSaldo();

        poupanca.depositar(300);
        poupanca.sacar(100);
        poupanca.aplicarRendimento();
        poupanca.exibirSaldo();
    }
}

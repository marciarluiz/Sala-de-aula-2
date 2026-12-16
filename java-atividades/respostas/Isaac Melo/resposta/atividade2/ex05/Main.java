package ex05;

public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Carla", 500.0, 5.0);
        ContaPoupanca poupanca = new ContaPoupanca("Bruno", 1000.0, 0.5);

        corrente.exibirSaldo();
        corrente.depositar(200.0);
        corrente.sacar(100.0);
        corrente.sacar(1000.0);
        corrente.depositar(-50.0);
        corrente.exibirSaldo();

        poupanca.exibirSaldo();
        poupanca.depositar(500.0);
        poupanca.sacar(300.0);
        poupanca.sacar(5000.0);
        poupanca.exibirSaldo();
    }
}
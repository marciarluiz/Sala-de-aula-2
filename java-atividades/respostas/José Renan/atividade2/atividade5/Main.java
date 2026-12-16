public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("José Renan", 1500.00, 7.50);
        ContaPoupanca poupanca = new ContaPoupanca("Maria Clara Santos", 1200.00, 0.8);
        corrente.depositar(400.00);
        corrente.sacar(300.00);
        corrente.exibirSaldo();
        poupanca.depositar(250.00);
        poupanca.sacar(200.00);
        poupanca.exibirSaldo();
    }
}

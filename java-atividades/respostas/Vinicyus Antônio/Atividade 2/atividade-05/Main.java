public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Joao Pereira", 1000.00, 2.50);
        ContaPoupanca poupanca = new ContaPoupanca("Maria Lima", 2000.00, 0.5);

        System.out.println("=== Conta Corrente ===");
        corrente.depositar(500.00);
        corrente.sacar(300.00);
        corrente.sacar(5000.00);   // saldo insuficiente
        corrente.depositar(-50.00); // valor invalido
        corrente.exibirSaldo();

        System.out.println();
        System.out.println("=== Conta Poupanca ===");
        poupanca.depositar(800.00);
        poupanca.sacar(1000.00);
        poupanca.sacar(0);          // valor invalido
        poupanca.sacar(10000.00);   // saldo insuficiente
        poupanca.exibirSaldo();
    }
}

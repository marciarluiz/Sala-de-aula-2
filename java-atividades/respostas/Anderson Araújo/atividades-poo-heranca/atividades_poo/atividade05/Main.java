public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Ana Paula", 1000.00, 2.50);
        ContaPoupanca poupanca = new ContaPoupanca("Bruno Alves", 2000.00, 0.005);

        System.out.println("=== Conta corrente ===");
        corrente.exibirSaldo();
        corrente.depositar(500);
        corrente.sacar(200);
        corrente.sacar(5000);   // deve falhar: saldo insuficiente
        corrente.sacar(-10);    // deve falhar: valor inválido
        corrente.exibirSaldo();

        System.out.println();
        System.out.println("=== Conta poupança ===");
        poupanca.exibirSaldo();
        poupanca.depositar(300);
        poupanca.sacar(500);
        poupanca.sacar(3000);   // deve falhar: saldo insuficiente
        poupanca.depositar(-50); // deve falhar: valor inválido
        poupanca.exibirSaldo();
    }
}

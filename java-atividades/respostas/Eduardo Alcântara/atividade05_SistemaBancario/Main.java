public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("João", 1000.00, 5.00);
        ContaPoupanca cp = new ContaPoupanca("Maria", 1000.00, 0.005);

        System.out.println("=== Conta Corrente ===");
        cc.depositar(500);
        cc.sacar(200);       // desconta 200 + 5 de taxa
        cc.sacar(5000);      // saldo insuficiente
        cc.depositar(-50);   // inválido
        cc.exibirSaldo();

        System.out.println("\n=== Conta Poupança ===");
        cp.depositar(500);
        cp.sacar(200);       // sem taxa
        cp.sacar(0);         // inválido
        cp.aplicarRendimento();
        cp.exibirSaldo();
    }
}

package atividade05;

public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Welligton", 1000.00, 2.50);
        ContaPoupanca cp = new ContaPoupanca("Welligton", 2000.00, 0.005);

        System.out.println("=== Conta Corrente ===");
        cc.exibirSaldo();
        cc.depositar(500);
        cc.sacar(200);
        cc.sacar(5000);  // saldo insuficiente
        cc.depositar(-50); // inválido
        cc.exibirSaldo();

        System.out.println();
        System.out.println("=== Conta Poupança ===");
        cp.exibirSaldo();
        cp.depositar(300);
        cp.sacar(500);
        cp.sacar(-10);   // inválido
        cp.aplicarRendimento();
        cp.exibirSaldo();
    }
}

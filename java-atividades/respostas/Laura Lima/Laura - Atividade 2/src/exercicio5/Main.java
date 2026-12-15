package exercicio5;

public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Laura", 1000.00, 5.00);
        ContaPoupanca cp = new ContaPoupanca("Pedro", 800.00, 0.005);

        cc.depositar(200.00);
        cc.sacar(300.00);
        cc.exibirSaldo();

        System.out.println("---");

        cp.depositar(100.00);
        cp.sacar(950.00); // Bloqueado pela regra de saldo não negativo
        cp.sacar(200.00);
        cp.exibirSaldo();
    }
}
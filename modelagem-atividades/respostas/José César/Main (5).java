public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Maria", 1000, 5);
        ContaPoupanca cp = new ContaPoupanca("João", 2000, 0.005);

        System.out.println("=== Conta Corrente ===");
        cc.depositar(500);
        cc.sacar(200);
        cc.exibirSaldo();

        System.out.println();
        System.out.println("=== Conta Poupança ===");
        cp.depositar(300);
        cp.sacar(1000);
        cp.exibirSaldo();
        cp.sacar(5000);
        cp.depositar(-10);
        cp.exibirSaldo();
    }
}

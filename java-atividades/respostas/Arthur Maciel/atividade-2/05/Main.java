public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Arthur", 500.0, 5.0);
        ContaPoupanca cp = new ContaPoupanca("Maria", 800.0, 0.005);

        cc.depositar(200.0);
        cc.sacar(100.0);
        cc.exibirSaldo();

        cp.depositar(150.0);
        cp.sacar(200.0);
        cp.exibirSaldo();
    }
}
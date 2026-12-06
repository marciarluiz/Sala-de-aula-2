public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Kevin Riquelmi", 1000.00, 5.00);
        ContaPoupanca cp = new ContaPoupanca("Ana Souza", 1000.00, 0.01);

        cc.depositar(500.00);
        cc.sacar(200.00);
        cc.exibirSaldo();

        cp.depositar(500.00);
        cp.sacar(200.00);
        cp.exibirSaldo();
    }
}

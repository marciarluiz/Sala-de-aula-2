public class Main {
    public static void main(String[] args) {
        ContaCorrente c = new ContaCorrente("Paulo", 100, 2);
        ContaPoupanca p = new ContaPoupanca("Lia", 100, 0.005);
        c.depositar(50); c.sacar(20); c.sacar(200); c.exibirSaldo();
        p.depositar(50); p.sacar(20); p.sacar(-5); p.exibirSaldo();
    }
}

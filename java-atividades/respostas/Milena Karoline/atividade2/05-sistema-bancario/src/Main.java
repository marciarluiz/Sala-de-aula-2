public class Main {
    public static void main(String[] args) {
        ContaCorrente contaCorrente = new ContaCorrente("João Silva", 1000.0, 5.0);
        ContaPoupanca contaPoupanca = new ContaPoupanca("Maria Santos", 2000.0, 2.0);

        contaCorrente.depositar(500.0);
        contaCorrente.sacar(200.0);
        contaCorrente.exibirSaldo();
        System.out.println();
        contaCorrente.sacar(5000.0);
        contaCorrente.exibirSaldo();
        System.out.println();
        contaPoupanca.depositar(300.0);
        contaPoupanca.sacar(400.0);
        contaPoupanca.aplicarRendimento();
        contaPoupanca.exibirSaldo();
    }
}

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Milena Karoline dos Santos Souza", 12345, 0.0);
        Cliente cliente = new Cliente("Milena Karoline dos Santos Souza", "000.000.000-00", conta);
        Transacao deposito = new Transacao("Deposito", 1000.0, "08/12/2026", conta);
        Transacao saque = new Transacao("Saque", 500.0, "08/12/2026", conta);

        cliente.exibirDados();
        conta.depositar(1000.0);
        deposito.exibirTransacao();
        conta.sacar(500.0);
        saque.exibirTransacao();
        conta.exibirSaldo();
    }
}

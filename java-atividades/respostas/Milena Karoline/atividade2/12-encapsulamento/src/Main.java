public class Main {
    public static void main(String[] args) {
        // O saldo e private: ninguem altera o saldo diretamente,
        // so pelos metodos depositar() e sacar().
        ContaBancaria conta = new ContaBancaria(1234, "Milena", 1000.0);
        Cliente cliente = new Cliente("Milena", "111.222.333-44", conta);
        Transacao deposito = new Transacao("deposito", 500.0);
        Transacao saque = new Transacao("saque", 150.0);

        cliente.exibirDados();
        deposito.registrar(conta);
        saque.registrar(conta);
        conta.exibirSaldo();
    }
}

public class ContaBancaria {
    private String titular;
    private String numeroConta;
    private double saldo;

    public ContaBancaria(String titular, String numeroConta, double saldoInicial) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = Math.max(0, saldoInicial);
    }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
        else System.out.println("O depósito precisa ser positivo.");
    }

    public void sacar(double valor) {
        if (valor <= 0) System.out.println("O saque precisa ser positivo.");
        else if (valor > saldo) System.out.println("Saldo insuficiente.");
        else saldo -= valor;
    }

    public void exibirSaldo() {
        System.out.printf("%s (conta %s): R$ %.2f%n", titular, numeroConta, saldo);
    }

    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria("André", "1045-2", 250.00);
        conta1.depositar(100.00);
        conta1.sacar(70.00);
        conta1.exibirSaldo();
    }
}

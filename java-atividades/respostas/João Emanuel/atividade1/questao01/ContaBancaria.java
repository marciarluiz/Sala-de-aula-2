public class ContaBancaria {
    private String titular;
    private String numeroConta;
    private double saldo;

    public ContaBancaria(String titular, String numeroConta, double saldo) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    public void depositar(double valor) { if (valor > 0) saldo += valor; }

    public void sacar(double valor) { if (valor > 0 && valor <= saldo) saldo -= valor; else System.out.println("Saque inválido"); }

    public void exibirSaldo() { System.out.printf("%s (%s): R$ %.2f%n", titular, numeroConta, saldo); }
}

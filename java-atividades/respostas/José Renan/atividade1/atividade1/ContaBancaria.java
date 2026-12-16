// Conta simples usada para treinar depósito, saque e consulta de saldo
public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;

    public ContaBancaria(String titular, int numeroConta, double saldoInicial) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Depósito recusado: informe um valor positivo.");
            return;
        }
        saldo += valor;
        System.out.printf("Entrada de R$ %.2f registrada.%n", valor);
    }

    public void sacar(double valor) {
        if (valor <= 0 || valor > saldo) {
            System.out.println("Saque não realizado: valor inválido ou saldo insuficiente.");
            return;
        }
        saldo -= valor;
        System.out.printf("Saída de R$ %.2f registrada.%n", valor);
    }

    public void exibirSaldo() {
        System.out.printf("Conta %d | Titular: %s | Saldo: R$ %.2f%n", numeroConta, titular, saldo);
    }
}

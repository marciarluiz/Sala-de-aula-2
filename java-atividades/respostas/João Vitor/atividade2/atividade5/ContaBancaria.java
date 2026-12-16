/*
 * Atividade 5 - Sistema Bancário
 * Autor: João Vitor Pereira Maciel
 * O saldo só muda pelos métodos depositar e sacar.
 */
public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    // Apenas as subclasses ajustam o saldo diretamente (ex.: cobrança de taxa).
    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Depósito não realizado: informe um valor positivo.");
            return;
        }
        saldo += valor;
        System.out.printf("Crédito de R$ %.2f lançado na conta de %s.%n", valor, titular);
    }

    public void sacar(double valor) {
        if (valor <= 0 || valor > saldo) {
            System.out.println("Saque não realizado: valor inválido ou saldo insuficiente.");
            return;
        }
        saldo -= valor;
        System.out.printf("Débito de R$ %.2f na conta de %s.%n", valor, titular);
    }

    public void exibirSaldo() {
        System.out.printf("Conta de %s -> saldo de R$ %.2f%n", titular, saldo);
    }
}

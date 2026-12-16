public class ContaBancaria {
    private String titular;
    private double saldo;
    public ContaBancaria(String titular, double saldo) { this.titular = titular; this.saldo = saldo; }
    public String getTitular() { return titular; }
    public void setTitular(String titular) { this.titular = titular; }
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public void depositar(double valor) {
        if (valor <= 0) { System.out.println("Depósito recusado: valor precisa ser positivo."); return; }
        saldo += valor;
        System.out.printf("Depósito de R$ %.2f feito para %s.%n", valor, titular);
    }
    public void sacar(double valor) {
        if (valor <= 0 || valor > saldo) { System.out.println("Saque recusado."); return; }
        saldo -= valor;
        System.out.printf("Saque de R$ %.2f feito por %s.%n", valor, titular);
    }
    public void exibirSaldo() { System.out.printf("%s | saldo atual: R$ %.2f%n", titular, saldo); }
}

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = Math.max(0, saldo);
    }

    public void depositar(double valor) { if (valor > 0) saldo += valor; else System.out.println("Depósito inválido"); }

    public void sacar(double valor) { if (valor > 0 && valor <= saldo) saldo -= valor; else System.out.println("Saque inválido"); }

    public void exibirSaldo() { System.out.printf("%s | saldo: R$ %.2f%n", titular, saldo); }
}

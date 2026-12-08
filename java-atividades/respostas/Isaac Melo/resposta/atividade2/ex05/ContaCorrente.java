package ex05;

public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        double total = valor + taxaSaque;

        if (valor <= 0) {
            System.out.println("Valor de saque inválido!");
        } else if (total > getSaldo()) {
            System.out.println("Saldo insuficiente! Saque + taxa = R$ " + total + ", saldo: R$ " + getSaldo());
        } else {
            setSaldo(getSaldo() - total);
            System.out.println("Saque de R$ " + valor + " realizado (taxa de R$ " + taxaSaque + ").");
        }
    }

    @Override
    public void exibirSaldo() {
        super.exibirSaldo();
        System.out.println("Taxa de saque: R$ " + taxaSaque);
    }
}
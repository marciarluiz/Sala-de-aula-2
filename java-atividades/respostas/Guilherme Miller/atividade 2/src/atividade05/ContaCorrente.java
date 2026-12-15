package atividade05;

public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    public void setTaxaSaque(double taxaSaque) {
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Saque invalido: o valor deve ser positivo.");
            return;
        }
        double total = valor + taxaSaque;
        if (total > getSaldo()) {
            System.out.printf("Saldo insuficiente (saque + taxa de R$ %.2f = R$ %.2f).%n", taxaSaque, total);
            return;
        }
        setSaldo(getSaldo() - total);
        System.out.printf("Saque de R$ %.2f realizado (taxa de R$ %.2f cobrada).%n", valor, taxaSaque);
    }
}

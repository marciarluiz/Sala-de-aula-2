package atividade05;

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento; // ex.: 0.005 = 0,5%

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        super.sacar(valor); // sem cobrança de taxa
    }

    public void aplicarRendimento() {
        double rendimento = getSaldo() * taxaRendimento;
        setSaldo(getSaldo() + rendimento);
        System.out.printf("Rendimento de R$ %.2f aplicado.%n", rendimento);
    }
}

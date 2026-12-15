package atividade05;

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento; // em percentual, ex.: 0.5 = 0,5%

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        // Poupanca: saque sem cobranca de taxas
        if (valor <= 0) {
            System.out.println("Saque invalido: o valor deve ser positivo.");
            return;
        }
        if (valor > getSaldo()) {
            System.out.println("Saldo insuficiente para o saque.");
            return;
        }
        setSaldo(getSaldo() - valor);
        System.out.printf("Saque de R$ %.2f realizado (sem taxas).%n", valor);
    }
}

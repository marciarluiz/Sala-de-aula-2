package Atividade_05;

public class ContaPoupanca extends ContaBancaria {

    private double taxaRendimento;

    // Construtor
    public ContaPoupanca(String titular, double saldo,
                         double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }

    // Sobrescrita do método sacar
    @Override
    public void sacar(double valor) {
        super.sacar(valor);
    }
}

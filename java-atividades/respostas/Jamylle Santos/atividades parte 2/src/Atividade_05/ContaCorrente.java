package Atividade_05;

public class ContaCorrente extends ContaBancaria {

    private double taxaSaque;

    // Construtor
    public ContaCorrente(String titular, double saldo,
                         double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = Math.max(0, taxaSaque);
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    public void setTaxaSaque(double taxaSaque) {
        if (taxaSaque >= 0) {
            this.taxaSaque = taxaSaque;
        }
    }

    // Sobrescrita do método sacar
    @Override
    public void sacar(double valor) {
        if (valor > 0) {
            super.sacar(valor + taxaSaque);
        } else {
            System.out.println("Valor inválido!");
        }
    }
}

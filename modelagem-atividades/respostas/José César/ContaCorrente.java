public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() { return taxaSaque; }
    public void setTaxaSaque(double taxaSaque) { this.taxaSaque = taxaSaque; }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
            return;
        }
        // O saque desconta também a taxa fixa
        super.sacar(valor + taxaSaque);
    }
}

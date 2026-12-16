public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        System.out.println("Saque na poupança (sem taxa):");
        super.sacar(valor);
    }

    @Override
    public void exibirSaldo() {
        System.out.println("Conta poupança");
        super.exibirSaldo();
        System.out.printf("Taxa de rendimento: %.2f%%%n", taxaRendimento * 100);
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }
}

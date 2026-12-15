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
        double total = valor + taxaSaque;
        if (valor > 0 && total <= getSaldo()) {
            setSaldo(getSaldo() - total);
            System.out.println("Saque de R$ " + valor + " realizado (taxa de R$ " + taxaSaque + ").");
        } else {
            System.out.println("Saque não realizado: valor inválido ou saldo insuficiente.");
        }
    }

    @Override
    public void exibirSaldo() {
        System.out.println("--- Conta Corrente ---");
        super.exibirSaldo();
    }
}

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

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

    public void aplicarRendimento() {
        setSaldo(getSaldo() + getSaldo() * taxaRendimento / 100);
        System.out.println("Rendimento de " + taxaRendimento + "% aplicado.");
    }

    @Override
    public void sacar(double valor) {
        if (valor > 0 && valor <= getSaldo()) {
            setSaldo(getSaldo() - valor);
            System.out.println("Saque de R$ " + valor + " realizado (sem taxa).");
        } else {
            System.out.println("Saque não realizado: valor inválido ou saldo insuficiente.");
        }
    }

    @Override
    public void exibirSaldo() {
        System.out.println("--- Conta Poupança ---");
        super.exibirSaldo();
    }
}

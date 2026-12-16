public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;
    public ContaPoupanca(String titular, double saldo, double taxaRendimento) { super(titular, saldo); this.taxaRendimento = taxaRendimento; }
    public double getTaxaRendimento() { return taxaRendimento; }
    public void setTaxaRendimento(double taxaRendimento) { this.taxaRendimento = taxaRendimento; }

    @Override public void sacar(double valor) {
        if (valor <= 0 || valor > getSaldo()) { System.out.println("Saque recusado."); return; }
        setSaldo(getSaldo() - valor);
        System.out.printf("Saque de R$ %.2f sem cobrança de taxa.%n", valor);
    }
}

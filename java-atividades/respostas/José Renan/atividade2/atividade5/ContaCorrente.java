public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;
    public ContaCorrente(String titular, double saldo, double taxaSaque) { super(titular, saldo); this.taxaSaque = taxaSaque; }
    public double getTaxaSaque() { return taxaSaque; }
    public void setTaxaSaque(double taxaSaque) { this.taxaSaque = taxaSaque; }

    @Override public void sacar(double valor) {
        double total = valor + taxaSaque;
        if (valor <= 0 || total > getSaldo()) {
            System.out.println("Saque recusado: valor inválido ou saldo insuficiente para valor + taxa.");
            return;
        }
        setSaldo(getSaldo() - total);
        System.out.printf("Saque de R$ %.2f com taxa de R$ %.2f.%n", valor, taxaSaque);
    }
}

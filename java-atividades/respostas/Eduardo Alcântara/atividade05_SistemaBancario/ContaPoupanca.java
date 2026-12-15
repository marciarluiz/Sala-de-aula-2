public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento; // ex.: 0.005 = 0,5%

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() { return taxaRendimento; }
    public void setTaxaRendimento(double taxaRendimento) { this.taxaRendimento = taxaRendimento; }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Saque inválido: o valor deve ser positivo.");
        } else if (valor > getSaldo()) {
            System.out.println("Saldo insuficiente.");
        } else {
            setSaldo(getSaldo() - valor); // sem taxa
            System.out.printf("Saque de R$ %.2f realizado (sem taxa).%n", valor);
        }
    }

    public void aplicarRendimento() {
        double rendimento = getSaldo() * taxaRendimento;
        setSaldo(getSaldo() + rendimento);
        System.out.printf("Rendimento de R$ %.2f aplicado.%n", rendimento);
    }
}

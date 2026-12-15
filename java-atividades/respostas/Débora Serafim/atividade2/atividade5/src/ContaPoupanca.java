public class ContaPoupanca extends ContaBancaria {
    private double taxaDeRenda;

    public ContaPoupanca(String titular, double saldo, double taxaDeRenda) {
        super(titular, saldo);
        this.taxaDeRenda = taxaDeRenda;
    }

    public double getTaxaDeRenda() {
        return taxaDeRenda;
    }

    public void setTaxaDeRenda(double taxaDeRenda) {
        this.taxaDeRenda = taxaDeRenda;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Saque inválido: o valor deve ser positivo.");
            return;
        }
        if (valor > getSaldo()) {
            System.out.println("Saldo insuficiente para sacar R$ " + String.format("%.2f", valor) + ".");
            return;
        }
        setSaldo(getSaldo() - valor);
        System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado.");
    }
}
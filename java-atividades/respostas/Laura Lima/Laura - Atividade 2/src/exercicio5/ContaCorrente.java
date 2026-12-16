package exercicio5;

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
        double total = valor + taxaSaque;
        if (valor > 0 && total <= getSaldo()) {
            setSaldo(getSaldo() - total);
            System.out.printf("Saque de R$ %.2f (+ R$ %.2f taxa) realizado.%n", valor, taxaSaque);
        } else {
            System.out.println("Erro na Conta Corrente: Saldo insuficiente para saque + taxa ou valor inválido.");
        }
    }
}
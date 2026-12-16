public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque >= 0 ? taxaSaque : 0.0;
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    public void setTaxaSaque(double taxaSaque) {
        if (taxaSaque >= 0) {
            this.taxaSaque = taxaSaque;
        }
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque invalido. Informe um valor positivo.");
            return;
        }
        double totalDebito = valor + taxaSaque;
        if (totalDebito <= getSaldo()) {
            setSaldo(getSaldo() - totalDebito);
            System.out.printf("Saque de R$ %.2f (taxa R$ %.2f) realizado na Conta Corrente de %s.%n",
                    valor, taxaSaque, getTitular());
        } else {
            System.out.println("Saldo insuficiente considerando a taxa de saque.");
        }
    }
}
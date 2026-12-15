
    public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldoInicial, double taxaSaque) {
        super(titular, saldoInicial);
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
        if (valor > 0) {
            double valorTotal = valor + taxaSaque;
            if (getSaldo() >= valorTotal) {
                setSaldo(getSaldo() - valorTotal);
                System.out.println("Saque de R$ " + valor + " realizado com sucesso. (Taxa cobrada: R$ " + taxaSaque + ")");
            } else {
                System.out.println("Saldo insuficiente (o valor total com a taxa de R$ " + taxaSaque + " excede o saldo).");
            }
        } else {
            System.out.println("Valor de saque inválido! Deve ser positivo.");
        }
    }
}
    


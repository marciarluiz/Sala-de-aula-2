/*
 * Atividade 5 - Na conta corrente, cada saque cobra uma taxa fixa.
 */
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
        if (valor <= 0 || total > getSaldo()) {
            System.out.println("Saque não realizado: saldo não cobre o valor mais a taxa.");
            return;
        }
        setSaldo(getSaldo() - total);
        System.out.printf("Saque de R$ %.2f com taxa de R$ %.2f (total R$ %.2f).%n",
                valor, taxaSaque, total);
    }
}

public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = Math.max(0, taxaSaque);
    }

    @Override public void sacar(double valor) { if (valor > 0) super.sacar(valor + taxaSaque); else System.out.println("Saque inválido"); }
}

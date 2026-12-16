
package atividadee5;

public class ContaCorrente extends ContaBancaria {

    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        double valorTotal = valor + taxaSaque;

        if (valor > 0 && valorTotal <= getSaldo()) {
            super.sacar(valorTotal);
            System.out.println("Taxa de saque: R$ " + taxaSaque);
        } else {
            System.out.println("Saque inválido ou saldo insuficiente.");
        }
    }
}



package atividadee5;

public class ContaPoupanca extends ContaBancaria {

    private double taxaRenda;

    public ContaPoupanca(String titular, double saldo, double taxaRenda) {
        super(titular, saldo);
        this.taxaRenda = taxaRenda;
    }

    @Override
    public void sacar(double valor) {
        if (valor > 0 && valor <= getSaldo()) {
            super.sacar(valor);
        } else {
            System.out.println("Saque inválido ou saldo insuficiente.");
        }
    }
}

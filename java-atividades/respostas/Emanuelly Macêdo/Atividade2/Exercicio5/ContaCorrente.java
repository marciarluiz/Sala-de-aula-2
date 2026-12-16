package Atividade2.Exercicio5;

public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo,
                         double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        double total = valor + taxaSaque;

        if (valor > 0 && total <= saldo) {
            saldo -= total;
        }
    }
}

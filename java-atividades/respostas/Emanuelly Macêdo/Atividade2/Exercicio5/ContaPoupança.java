package Atividade2.Exercicio5;

public class ContaPoupança extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupança(String titular, double saldo,
                         double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
        }
    }

    public void aplicarRendimento() {
        saldo += saldo * taxaRendimento / 100;
    }
}

package ContaBancaria;

public class ContaPoupanca extends ContaBancaria {

    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {

        if (valor > 0 && debitar(valor)) {
            System.out.println("Saque realizado com sucesso! Sem taxa.");
        } else {
            System.out.println("Saque inválido ou saldo insuficiente!");
        }
    }
}


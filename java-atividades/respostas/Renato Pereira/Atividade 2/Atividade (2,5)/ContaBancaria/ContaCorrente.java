package ContaBancaria;
public class ContaCorrente extends ContaBancaria {

    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {

        double total = valor + taxaSaque;

        if (valor > 0 && debitar(total)) {
            System.out.println("Saque realizado com sucesso!");
            System.out.println("Taxa cobrada: R$ " + taxaSaque);
        } else {
            System.out.println("Saque inválido ou saldo insuficiente!");
        }
    }
}

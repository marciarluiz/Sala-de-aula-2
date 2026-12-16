package contaBancaria;

public class ContaBancaria {
    public String titular;
    public int numeroConta;
    public double saldo;

    public ContaBancaria(
            String titular,
            int numeroConta,
            double saldo) {

        if (titular == null) {
            System.out.println("Titular inválido!");
            return;
        }

        if (numeroConta <= 0) {
            System.out.println("Número de conta inválido!");
            return;
        }

        if (saldo < 0) {
            System.out.println("Saldo insulficiente!");
            return;
        }

        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    public void deposito(double valorDeposito) {
        if (valorDeposito <= 0) {
            System.out.println("Depósito inválido!");
            return;
        }

        this.saldo += valorDeposito;
    }

    public void saque(double valorSaque) {
        if (valorSaque <= 0 || valorSaque > this.saldo) {
            System.out.println("Saldo inválido!");
            return;
        }

        this.saldo -= valorSaque;
    }

    public void exibirSaldo() {
        System.out.println("\n==== Conta bancária ====");
        System.out.println("Titular da conta: " + this.titular);
        System.out.println("Número da conta: " + this.numeroConta);
        System.out.println("Saldo: " + this.saldo);
    }
}

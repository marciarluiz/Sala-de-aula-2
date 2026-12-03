package ContaBancaria;
public class ContaBancaria {

    // Atributos
    String titular;
    int numeroConta;
    double saldo;

    // Construtor
    public ContaBancaria() {
        this.titular = "João";
        this.numeroConta = 12345;
        this.saldo = 0.0;
    }

    // Método depositar
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito realizado com sucesso!");
        } else {
            System.out.println("Valor inválido!");
        }
    }

    // Método sacar
    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente ou valor inválido!");
        }
    }

    // Método exibirSaldo
    public void exibirSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Número da conta: " + numeroConta);
        System.out.println("Saldo atual: R$ " + saldo);
    }
}

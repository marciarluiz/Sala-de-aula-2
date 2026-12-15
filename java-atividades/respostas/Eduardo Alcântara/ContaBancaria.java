class ContaBancaria {
    String titular;
    int numeroConta;
    double saldo;

    void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("Depósito de R$ %.2f realizado.%n", valor);
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente para saque.");
        } else {
            saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado.%n", valor);
        }
    }

    void exibirSaldo() {
        System.out.printf("Titular: %s | Conta: %d | Saldo: R$ %.2f%n", titular, numeroConta, saldo);
    }
}

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.titular = "Maria Silva";
        conta1.numeroConta = 12345;
        conta1.saldo = 500;

        conta1.exibirSaldo();
        conta1.depositar(250);
        conta1.sacar(100);
        conta1.sacar(1000); // teste: saldo insuficiente
        conta1.exibirSaldo();
    }
}

public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;

    public void setTitular(String titular) { this.titular = titular; }
    public void setNumeroConta(int numeroConta) { this.numeroConta = numeroConta; }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido.");
            return;
        }
        saldo += valor;
        System.out.printf("Depósito de R$ %.2f realizado.%n", valor);
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente para saque de R$ " + String.format("%.2f", valor) + ".");
        } else {
            saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado.%n", valor);
        }
    }

    public void exibirSaldo() {
        System.out.printf("Titular: %s | Conta: %d | Saldo: R$ %.2f%n", titular, numeroConta, saldo);
    }

    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.setTitular("Maria Silva");
        conta1.setNumeroConta(12345);

        conta1.exibirSaldo();
        conta1.depositar(1000);
        conta1.sacar(250.50);
        conta1.sacar(5000); // deve falhar
        conta1.exibirSaldo();
    }
}

public class ContaBancaria {

    // Atributos
    private String titular;
    private int numeroConta;
    private double saldo;

    // Getters e Setters
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    // Métodos
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente para saque de R$ " + valor + ".");
        } else {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso.");
        }
    }

    public void exibirSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Conta: " + numeroConta);
        System.out.println("Saldo atual: R$ " + saldo);
    }

    // Método main
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();

        conta1.setTitular("Edylson Diniz");
        conta1.setNumeroConta(12345);

        conta1.exibirSaldo();
        System.out.println();

        conta1.depositar(1000.00);
        conta1.exibirSaldo();
        System.out.println();

        conta1.sacar(250.00);
        conta1.exibirSaldo();
        System.out.println();

        // Teste de saque maior que o saldo
        conta1.sacar(2000.00);
        conta1.exibirSaldo();
    }
}

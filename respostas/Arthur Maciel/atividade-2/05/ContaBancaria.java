public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo >= 0 ? saldo : 0.0;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        }
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("Deposito de R$ %.2f realizado para %s.%n", valor, titular);
        } else {
            System.out.println("Valor de deposito invalido. Informe um valor positivo.");
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque invalido. Informe um valor positivo.");
            return;
        }
        if (valor <= saldo) {
            saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado para %s.%n", valor, titular);
        } else {
            System.out.println("Saldo insuficiente para o saque.");
        }
    }

    public void exibirSaldo() {
        System.out.printf("Titular: %s | Saldo atual: R$ %.2f%n", titular, saldo);
    }
}
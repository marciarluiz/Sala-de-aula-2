public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = Math.max(0.0, saldoInicial);
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.printf("Depósito de R$ %.2f realizado na conta de %s.%n", valor, this.titular);
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && this.saldo >= valor) {
            this.saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado na conta de %s.%n", valor, this.titular);
            return true;
        }
        System.out.printf("Saque de R$ %.2f não autorizado para %s (saldo insuficiente ou valor inválido).%n", valor, this.titular);
        return false;
    }

    public void exibirSaldo() {
        System.out.printf("Titular: %s | Saldo atual: R$ %.2f%n", this.titular, this.saldo);
    }

    public String getTitular() {
        return titular;
    }

    protected double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}

public class SistemaBancario {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Ana Souza", 1000.00, 5.00);
        ContaPoupanca cp = new ContaPoupanca("Carlos Lima", 1500.00, 0.005);

        System.out.println("--- Saldos Iniciais ---");
        cc.exibirSaldo();
        cp.exibirSaldo();

        System.out.println("\n--- Depósitos ---");
        cc.depositar(250.00);
        cp.depositar(500.00);

        System.out.println("\n--- Saques ---");
        cc.sacar(200.00); // Desconta R$ 200,00 + R$ 5,00 de taxa = R$ 205,00
        cp.sacar(300.00); // Desconta R$ 300,00 sem taxa

        System.out.println("\n--- Saldos Atualizados ---");
        cc.exibirSaldo();
        cp.exibirSaldo();
    }
}
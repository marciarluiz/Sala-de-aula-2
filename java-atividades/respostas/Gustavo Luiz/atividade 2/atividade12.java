public class ContaBancaria {
    // Atributo encapsulado: não pode ser modificado diretamente de fora da classe
    private double saldo;

    public ContaBancaria(double saldoInicial) {
        this.saldo = Math.max(0.0, saldoInicial);
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            return true;
        }
        return false;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria(500.0);
        conta.depositar(200.0);
        conta.sacar(150.0);

        System.out.println("Saldo atual: R$ " + conta.getSaldo());
    }
}
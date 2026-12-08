public class ContaBancaria {
    String titular;
    double saldo;
    String numeroConta;

    void depositar(double valor) {
        saldo = saldo + valor;
    }

    void sacar(double valor) {
        saldo = saldo - valor;
    }

    void exibirSaldo() {
        System.out.println(titular + " seu saldo é " + saldo + " e o numero da sua conta é " + numeroConta);
    }

    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.titular = "Isaac";
        conta1.saldo = 3.00;
        conta1.numeroConta = "1";

        conta1.exibirSaldo();
        conta1.depositar(50.0);
        conta1.sacar(20.0);
        conta1.exibirSaldo();
    }
}
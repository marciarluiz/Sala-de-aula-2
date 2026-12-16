package exercicio1;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.titular = "João Silva";
        conta1.numeroConta = "12345-6";
        conta1.saldo = 500.0;

        conta1.exibirSaldo();
        conta1.depositar(250.0);
        conta1.sacar(100.0);
        conta1.exibirSaldo();
    }
}
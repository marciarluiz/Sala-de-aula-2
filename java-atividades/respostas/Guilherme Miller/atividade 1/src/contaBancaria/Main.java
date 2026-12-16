package contaBancaria;

public class Main {
    public static void main(String[] args) {
        ContaBancaria c1 = new ContaBancaria("Guilherme", 123, 90.90);
        c1.saque(0.90);
        c1.deposito(10);
        c1.exibirSaldo();
    }
}

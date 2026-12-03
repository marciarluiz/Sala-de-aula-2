package ContaBancaria;


public class Main {

    public static void main(String[] args) {

        ContaCorrente corrente =
            new ContaCorrente("João", 1000.00, 5.00);

        ContaPoupanca poupanca =
            new ContaPoupanca("Maria", 1500.00, 0.05);

        System.out.println("=== CONTA CORRENTE ===");

        corrente.exibirSaldo();

        corrente.depositar(200.00);

        corrente.sacar(100.00);

        corrente.exibirSaldo();

        System.out.println();

        System.out.println("=== CONTA POUPANÇA ===");

        poupanca.exibirSaldo();

        poupanca.depositar(300.00);

        poupanca.sacar(100.00);

        poupanca.exibirSaldo();
    }
}


package atividade01;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.setTitular("Maria Silva");
        conta1.setNumeroConta(12345);
        conta1.setSaldo(500.00);

        conta1.exibirSaldo();
        System.out.println("-----");

        conta1.depositar(250.00);
        conta1.sacar(100.00);
        conta1.sacar(1000.00); // deve falhar: saldo insuficiente
        System.out.println("-----");

        conta1.exibirSaldo();
    }
}

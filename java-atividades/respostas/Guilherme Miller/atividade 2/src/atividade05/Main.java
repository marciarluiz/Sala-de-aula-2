package atividade05;

public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Pedro Santos", 1500.00, 3.00);
        ContaPoupanca poupanca = new ContaPoupanca("Ana Oliveira", 2500.00, 0.8);

        System.out.println("=== Conta Corrente ===");
        corrente.depositar(700.00);
        corrente.sacar(400.00);
        corrente.sacar(6000.00); // saldo insuficiente
        corrente.depositar(-100.00); // valor invalido
        corrente.exibirSaldo();

        System.out.println();
        System.out.println("=== Conta Poupanca ===");
        poupanca.depositar(600.00);
        poupanca.sacar(1200.00);
        poupanca.sacar(0); // valor invalido
        poupanca.sacar(15000.00); // saldo insuficiente
        poupanca.exibirSaldo();
    }
}
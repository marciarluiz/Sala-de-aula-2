package atividade1.exercicio1;

public class App {
    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria();

        conta1.titular = "Emanuelly";
        conta1.numeroConta = 1234;
        conta1.saldo = 500;

        conta1.depositar(200);
        conta1.sacar(100);

        conta1.exibirSaldo();
    }
}

class ContaBancaria {
    String titular;
    int numeroConta;
    double saldo;

    void depositar(double valor) {
        saldo += valor;
    }

    void sacar(double valor) {
        saldo -= valor;
    }

    void exibirSaldo() {
        System.out.println("Saldo: " + saldo);
    }
}

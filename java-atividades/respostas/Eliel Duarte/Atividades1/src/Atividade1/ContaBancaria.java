package Atividade1;

public class ContaBancaria {
    private int numeroConta;
    private double saldo;
    private String titular;

    public ContaBancaria(String titular, int numeroConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0;

    }
    public void depositar(double valor){
        this.saldo += valor;
    }
    public boolean sacar(double valor){

        if (saldo - valor > 0) {
            this.saldo -= valor;
            return true;
        }
        return false;
    }

    public double getSaldo() {
        return saldo;
    }

}


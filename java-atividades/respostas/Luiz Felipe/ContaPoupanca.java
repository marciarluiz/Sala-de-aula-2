package atividade2.exercicio5;

public class ContaPoupanca extends ContaBancaria {

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
    }

    @Override
    public void sacar(double valor) {
        if (valor > 0 && valor <= getSaldo()) {
            atualizarSaldo(getSaldo() - valor);
            System.out.println("Saque realizado sem taxa!");
        } else {
            System.out.println("Saldo insuficiente ou valor inválido!");
        }
    }
}

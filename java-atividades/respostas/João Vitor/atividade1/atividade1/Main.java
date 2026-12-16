public class Main {
    public static void main(String[] args) {
        ContaBancaria minhaConta = new ContaBancaria();
        minhaConta.titular = "João Vitor Pereira Maciel";
        minhaConta.numeroConta = 48291;
        minhaConta.saldo = 1250.00;

        minhaConta.exibirSaldo();
        minhaConta.depositar(275.50);
        minhaConta.sacar(130.00);
        minhaConta.sacar(5000.00); // tentativa acima do saldo
        minhaConta.exibirSaldo();
    }
}

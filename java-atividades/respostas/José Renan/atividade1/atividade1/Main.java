public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("José Renan", 67890, 750.00);
        conta.exibirSaldo();
        conta.depositar(300.00);
        conta.sacar(180.00);
        conta.sacar(2000.00);
        conta.exibirSaldo();
    }
}

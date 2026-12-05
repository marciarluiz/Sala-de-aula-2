public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Lucas", "102-3", 100);
        conta.depositar(150);
        conta.sacar(80);
        conta.exibirSaldo();
    }
}

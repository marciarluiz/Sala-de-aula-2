public class App {
    public static void main(String[] args) throws Exception {
        
        ContaBancaria conta1 = new ContaBancaria();
        conta1.titular = "Johnata Ruan";
        conta1.numeroConta = 12232313;
        conta1.saldo = 30000.0;

        conta1.exibirSaldo();
        conta1.sacar(500);
        conta1.exibirSaldo();
        conta1.depositar(1000);
        conta1.exibirSaldo();
    }
}

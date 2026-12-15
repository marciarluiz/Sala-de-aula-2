public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Ana Souza", 5000.00, 1500.00);
        Vendedor vendedor = new Vendedor("Carlos Lima", 2500.00, 800.00);

        gerente.exibirDados();
        System.out.println();
        vendedor.exibirDados();
    }
}

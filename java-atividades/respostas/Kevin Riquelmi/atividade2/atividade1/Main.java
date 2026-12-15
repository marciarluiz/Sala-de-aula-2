public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos Silva", 5000.00, 1500.00);
        Vendedor vendedor = new Vendedor("Ana Souza", 3000.00, 800.00);

        gerente.exibirDados();
        vendedor.exibirDados();
    }
}

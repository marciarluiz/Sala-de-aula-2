public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Fernanda Costa", 6200.00, 1800.00);
        Vendedor vendedor = new Vendedor("Rafael Lima", 2800.00, 950.00);
        gerente.exibirDados();
        vendedor.exibirDados();
    }
}

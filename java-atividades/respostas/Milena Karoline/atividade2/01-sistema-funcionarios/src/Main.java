public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Ana Souza", 5000.0, 1500.0);
        Vendedor vendedor = new Vendedor("Carlos Lima", 3000.0, 800.0);

        gerente.exibirDados();
        System.out.println();
        vendedor.exibirDados();
    }
}

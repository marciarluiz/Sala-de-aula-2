public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos", 4000.0, 1200.0);
        Vendedor vendedor = new Vendedor("Ana", 2000.0, 850.0);

        gerente.exibirDados();
        vendedor.exibirDados();
    }
}
public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Ana", 5000, 1500);
        Vendedor vendedor = new Vendedor("Carlos", 2500, 800);

        System.out.println("=== Gerente ===");
        gerente.exibirDados();
        System.out.println();
        System.out.println("=== Vendedor ===");
        vendedor.exibirDados();
    }
}

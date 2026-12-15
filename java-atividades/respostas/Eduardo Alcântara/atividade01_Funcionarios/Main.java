public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos", 8000.00, 2500.00);
        Vendedor vendedor = new Vendedor("Fernanda", 3000.00, 1200.00);

        System.out.println("=== Gerente ===");
        gerente.exibirDados();
        System.out.println("=== Vendedor ===");
        vendedor.exibirDados();
        System.out.printf("%nSalário calculado do gerente: R$ %.2f%n", gerente.calcularSalario());
        System.out.printf("Salário calculado do vendedor: R$ %.2f%n", vendedor.calcularSalario());
    }
}

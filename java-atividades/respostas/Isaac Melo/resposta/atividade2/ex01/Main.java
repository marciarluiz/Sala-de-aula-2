package ex01;

public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carla", 5000.0, 1500.0);
        Vendedor vendedor = new Vendedor("Bruno", 2000.0, 800.0);

        gerente.exibirDados();
        System.out.println("Salário final do gerente: R$ " + gerente.calcularSalario());

        vendedor.exibirDados();
        System.out.println("Salário final do vendedor: R$ " + vendedor.calcularSalario());
    }
}
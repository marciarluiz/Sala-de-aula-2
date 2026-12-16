
package atividadee1;

public class Main {

    public static void main(String[] args) {

        // Criando um objeto Gerente
        Gerente gerente = new Gerente("Carlos", 3000.00, 500.00);

        // Criando um objeto Vendedor
        Vendedor vendedor = new Vendedor("Ana", 2000.00, 300.00);

        // Exibindo informações do gerente
        System.out.println("=== GERENTE ===");
        System.out.println("Nome: " + gerente.getNome());
        System.out.println("Salário: R$ " + gerente.getSalario());
        System.out.println("Bônus: R$ " + gerente.getBonus());
        System.out.println("Salário total: R$ " + gerente.calcularSalario());

        System.out.println();

        // Exibindo informações do vendedor
        System.out.println("=== VENDEDOR ===");
        System.out.println("Nome: " + vendedor.getNome());
        System.out.println("Salário: R$ " + vendedor.getSalario());
        System.out.println("Comissão: R$ " + vendedor.getComissao());
        System.out.println("Salário total: R$ " + vendedor.calcularSalario());
    }
}

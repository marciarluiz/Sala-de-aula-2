package Funcionario;
public class Main {
    public static void main(String[] args) {

        // Criando um objeto Gerente
        Gerente gerente = new Gerente("Carlos", 5000.00, 1500.00);

        // Criando um objeto Vendedor
        Vendedor vendedor = new Vendedor("Ana", 2000.00, 800.00);

        // Exibindo os dados do gerente
        System.out.println("DADOS DO GERENTE:");
        gerente.exibirDados();

        // Exibindo os dados do vendedor
        System.out.println("DADOS DO VENDEDOR:");
        vendedor.exibirDados();
    }
}

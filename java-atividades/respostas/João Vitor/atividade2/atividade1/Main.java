/*
 * Atividade 1 - Teste do sistema de funcionários.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Folha de pagamento ===");

        Gerente gerente = new Gerente("João Vitor Pereira Maciel", 7450.00, 1325.00);
        Vendedor vendedor = new Vendedor("Camila Duarte", 2640.00, 715.00);

        gerente.exibirDados();
        vendedor.exibirDados();
    }
}

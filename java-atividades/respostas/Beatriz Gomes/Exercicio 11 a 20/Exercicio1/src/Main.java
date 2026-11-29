public class Main {
    public static void main(String[] args){
        
        Gerente gerente = new Gerente("Carlos",4000.00,500.00);
        Vendedor vendedor = new Vendedor("Maria",2000.00,300.00);

        System.out.println("=== Dados do Gerente ===");
        gerente.exibirDados();

        System.out.println("\n=== Dados do Vendedor ===");
        vendedor.exibirDados();
    }
}

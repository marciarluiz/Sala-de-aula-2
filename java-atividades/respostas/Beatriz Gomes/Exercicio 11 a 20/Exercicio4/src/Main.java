public class Main {
    public static void main(String[] args) {

        ProdutoEletronico eletronico1 = new ProdutoEletronico("Smartphone", 2500.0, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Notebook", 4500.0, 24);
        
        ProdutoAlimenticio alimenticio1 = new ProdutoAlimenticio("Macarrao", 4.50, "10/12/2027");
        ProdutoAlimenticio alimenticio2 = new ProdutoAlimenticio("Azeite Extra Virgem", 40.0, "15/06/2028");
        
        System.out.println("=== PRODUTO ELETRONICO 1 ===");
        eletronico1.exibirProduto();

        System.out.println("\n=== PRODUTO ELETRONICO 2");
        eletronico2.exibirProduto();

        System.out.println("\n=== PRODUTO ALIMENTICIO 1 ===");
        alimenticio1.exibirProduto();

        System.out.println("\n=== PRODUTO ALIMENTICIO 2 ===");
        alimenticio2.exibirProduto();

    }


    
}

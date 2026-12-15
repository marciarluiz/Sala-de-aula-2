package Produto;
public class Main {

    public static void main(String[] args) {

        ProdutoEletronico eletronico1 =
            new ProdutoEletronico("Notebook", 3000.00, 12);

        ProdutoEletronico eletronico2 =
            new ProdutoEletronico("Celular", 2000.00, 24);

        ProdutoAlimenticio alimento1 =
            new ProdutoAlimenticio("Arroz", 30.00, "10/05/2027");

        ProdutoAlimenticio alimento2 =
            new ProdutoAlimenticio("Leite", 8.00, "15/01/2027");

        System.out.println("=== PRODUTOS ELETRÔNICOS ===");

        eletronico1.exibirProduto();
        System.out.println();

        eletronico2.exibirProduto();
        System.out.println();

        System.out.println("=== PRODUTOS ALIMENTÍCIOS ===");

        alimento1.exibirProduto();
        System.out.println();

        alimento2.exibirProduto();
    }
}

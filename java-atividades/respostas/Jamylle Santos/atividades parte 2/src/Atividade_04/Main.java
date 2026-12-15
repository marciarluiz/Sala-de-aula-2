package Atividade_04;

public class Main {
    public static void main(String[] args) {

        // Criando produtos eletrônicos
        ProdutoEletronico produto1 =
                new ProdutoEletronico("Notebook", 3000, 12);

        ProdutoEletronico produto2 =
                new ProdutoEletronico("Celular", 1500, 12);

        // Criando produtos alimentícios
        ProdutoAlimenticio produto3 =
                new ProdutoAlimenticio("Arroz", 30, "20/06/2027");

        ProdutoAlimenticio produto4 =
                new ProdutoAlimenticio("Leite", 8, "15/01/2027");

        // Exibindo os produtos
        System.out.println("PRODUTOS ELETRÔNICOS");

        produto1.exibirProduto();

        System.out.println("--------------------");

        produto2.exibirProduto();

        System.out.println("--------------------");
        System.out.println("PRODUTOS ALIMENTÍCIOS");

        produto3.exibirProduto();

        System.out.println("--------------------");

        produto4.exibirProduto();
    }
}

public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook", 3500.00, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Fone de ouvido", 250.00, 6);
        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Arroz 5kg", 28.90, "30/11/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Leite integral", 5.49, "15/03/2027");

        eletronico1.exibirProduto();
        System.out.println();
        eletronico2.exibirProduto();
        System.out.println();
        alimento1.exibirProduto();
        System.out.println();
        alimento2.exibirProduto();
    }
}

package ex04;

public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook", 3500.0, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Fone de ouvido", 200.0, 6);
        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Arroz 5kg", 30.0, "30/06/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Leite", 5.0, "15/03/2027");

        eletronico1.exibirProduto();
        eletronico2.exibirProduto();
        alimento1.exibirProduto();
        alimento2.exibirProduto();
    }
}
package atividade04;

public class Main {
    public static void main(String[] args) {
        ProdutoEletronico e1 = new ProdutoEletronico("Notebook", 3500.00, 12);
        ProdutoEletronico e2 = new ProdutoEletronico("Fone Bluetooth", 200.00, 6);
        ProdutoAlimenticio a1 = new ProdutoAlimenticio("Arroz 5kg", 28.00, "30/12/2026");
        ProdutoAlimenticio a2 = new ProdutoAlimenticio("Leite 1L", 6.50, "15/01/2027");

        e1.exibirProduto();
        System.out.println("--------------------");
        e2.exibirProduto();
        System.out.println("--------------------");
        a1.exibirProduto();
        System.out.println("--------------------");
        a2.exibirProduto();
    }
}

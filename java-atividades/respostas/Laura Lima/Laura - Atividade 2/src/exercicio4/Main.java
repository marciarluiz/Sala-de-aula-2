package exercicio4;

public class Main {
    public static void main(String[] args) {
        ProdutoEletronico pe1 = new ProdutoEletronico("Smartphone", 2000.00, 12);
        ProdutoEletronico pe2 = new ProdutoEletronico("Fone Bluetooth", 250.00, 6);

        ProdutoAlimenticio pa1 = new ProdutoAlimenticio("Café 500g", 20.00, "10/12/2026");
        ProdutoAlimenticio pa2 = new ProdutoAlimenticio("Azeite", 40.00, "15/05/2027");

        pe1.exibirProduto();
        System.out.println("---");
        pe2.exibirProduto();
        System.out.println("---");
        pa1.exibirProduto();
        System.out.println("---");
        pa2.exibirProduto();
    }
} 
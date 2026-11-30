public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Smartphone", 2000.00, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Fone Bluetooth", 350.00, 6);
        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Cafe 500g", 22.50, "30/12/2026");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Biscoito", 6.80, "15/03/2027");

        eletronico1.exibirInformacoes();
        System.out.println();
        eletronico2.exibirInformacoes();
        System.out.println();
        alimento1.exibirInformacoes();
        System.out.println();
        alimento2.exibirInformacoes();
    }
}

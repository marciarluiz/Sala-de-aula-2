public class Main {
    public static void main(String[] args) {
        ProdutoEletronico notebook = new ProdutoEletronico("Notebook", 3000.00, 12);
        ProdutoEletronico celular = new ProdutoEletronico("Celular", 1500.00, 24);
        ProdutoAlimento arroz = new ProdutoAlimento("Arroz 5kg", 30.00, "10/12/2027");
        ProdutoAlimento leite = new ProdutoAlimento("Leite 1L", 6.00, "20/03/2027");

        notebook.exibirDados();
        System.out.println();
        celular.exibirDados();
        System.out.println();
        arroz.exibirDados();
        System.out.println();
        leite.exibirDados();
    }
}
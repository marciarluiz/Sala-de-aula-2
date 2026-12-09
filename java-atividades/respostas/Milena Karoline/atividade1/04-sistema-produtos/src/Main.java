public class Main {
    public static void main(String[] args) {
        Categoria alimentos = new Categoria("Alimentos", "Produtos alimenticios");
        Produto produto1 = new Produto("Arroz", 25.0, 10);
        Produto produto2 = new Produto("Feijao", 12.0, 20);
        Produto produto3 = new Produto("Acucar", 8.0, 15);
        Estoque estoque1 = new Estoque("EST001", "Prateleira A", produto1);

        produto1.exibirProduto();
        produto2.exibirProduto();
        produto3.exibirProduto();
        produto1.aplicarDesconto(10.0);
        produto1.exibirProduto();
    }
}

public class App {
    public static void main(String[] args) throws Exception {
        
        Produto produto1 = new Produto("Sabonete",3.00,10);
        Produto produto2 = new Produto("detergente",5.00,13);
        Produto produto3 = new Produto("Chuveiro",35.00,23);

        produto1.exibirProduto();
        produto1.calcularEstoque();
        
        produto2.exibirProduto();
        produto2.calcularEstoque();

        produto3.exibirProduto();
        produto3.calcularEstoque();
        produto3.darDesconto(10);
    }
}

public class App {
    public static void main(String[] args) throws Exception {
        Produto2 produto1 = new Produto2();
        Produto2 produto2 = new Produto2();

        produto1.nome = "Sabonete";
        produto1.preco = 3.00;
        produto1.quantidade = 10;

        produto2.nome = "Detergente";
        produto2.preco = 5.00;
        produto2.quantidade = 3;

        produto1.adicionarEstoque(10);
        produto1.retirarEstoque(5);
        produto1.mostrarEstoque();

        produto2.adicionarEstoque(10);
        produto2.retirarEstoque(15);
        produto2.mostrarEstoque();
    }
}

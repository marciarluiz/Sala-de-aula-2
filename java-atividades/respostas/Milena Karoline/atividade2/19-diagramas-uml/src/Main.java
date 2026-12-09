public class Main {
    public static void main(String[] args) {
        // Diagrama de classes: Usuario, Pedido e Produto e seus relacionamentos.
        // (Casos de uso mostram atores e funcionalidades; sequencia mostra
        // as interacoes ao longo do tempo.)
        Usuario cliente = new Usuario("Ana", "ana@email.com");
        Produto produto = new Produto("Livro de Java", 89.90);
        Pedido pedido = new Pedido(1, cliente, produto);

        cliente.exibir();
        produto.exibir();
        pedido.exibir();
    }
}

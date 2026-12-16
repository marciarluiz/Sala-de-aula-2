public class Pedido {
    private int numero;
    private double total;
    private Usuario cliente;
    private Produto produto;

    public Pedido(int numero, Usuario cliente, Produto produto) {
        this.numero = numero;
        this.cliente = cliente;
        this.produto = produto;
        this.total = produto.getPreco();
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getTotal() {
        return total;
    }

    public Usuario getCliente() {
        return cliente;
    }

    public void setCliente(Usuario cliente) {
        this.cliente = cliente;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
        this.total = produto.getPreco();
    }

    public void exibir() {
        System.out.println("Pedido " + numero + " - Cliente: " + cliente.getNome() + " - Produto: " + produto.getNome() + " - Total: R$ " + total);
    }
}

public class MovimentacaoEstoque {
    private String tipo;
    private Produto produto;
    private int quantidade;
    private String data;

    public MovimentacaoEstoque(String tipo, Produto produto, int quantidade, String data) {
        this.tipo = tipo;
        this.produto = produto;
        this.quantidade = quantidade;
        this.data = data;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public boolean registrar() {
        if (tipo.equals("entrada")) {
            produto.adicionarEstoque(quantidade);
            return true;
        } else if (tipo.equals("saida")) {
            return produto.retirarEstoque(quantidade);
        }
        System.out.println("Tipo de movimentacao invalido: " + tipo + ".");
        return false;
    }

    public void mostrarMovimentacao() {
        System.out.println("Movimentacao: " + tipo + " - " + produto.getNome()
                + " - " + quantidade + " unidades - " + data);
    }

    @Override
    public String toString() {
        return "MovimentacaoEstoque [tipo=" + tipo + ", produto=" + produto.getNome()
                + ", quantidade=" + quantidade + ", data=" + data + "]";
    }
}

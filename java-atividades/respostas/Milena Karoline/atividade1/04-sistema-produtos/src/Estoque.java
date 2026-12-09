public class Estoque {
    private String codigo;
    private String local;
    private Produto produto;

    public Estoque(String codigo, String local, Produto produto) {
        this.codigo = codigo;
        this.local = local;
        this.produto = produto;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public void exibirEstoque() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Local: " + local);
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Quantidade: " + produto.getQuantidade());
    }
}

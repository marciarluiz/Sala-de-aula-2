import java.util.ArrayList;
import java.util.List;

public class Estoque {
    private String nome;
    private List<Produto> produtos;

    public Estoque(String nome) {
        this.nome = nome;
        this.produtos = new ArrayList<Produto>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public Produto buscarProduto(String nomeProduto) {
        for (Produto produto : produtos) {
            if (produto.getNome().equals(nomeProduto)) {
                return produto;
            }
        }
        return null;
    }

    public void mostrarEstoque() {
        System.out.println("Estoque: " + nome);
        for (Produto produto : produtos) {
            produto.mostrarEstoque();
        }
    }

    @Override
    public String toString() {
        return "Estoque [nome=" + nome + ", produtos=" + produtos.size() + "]";
    }
}

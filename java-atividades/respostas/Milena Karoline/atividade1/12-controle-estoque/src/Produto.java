public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        }
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void adicionarEstoque(int quantidadeAdicionada) {
        if (quantidadeAdicionada > 0) {
            quantidade += quantidadeAdicionada;
            System.out.println(quantidadeAdicionada + " unidades de " + nome + " adicionadas. Estoque atual: " + quantidade + ".");
        } else {
            System.out.println("Quantidade invalida para adicionar ao estoque de " + nome + ".");
        }
    }

    public boolean retirarEstoque(int quantidadeRetirada) {
        if (quantidadeRetirada <= 0) {
            System.out.println("Quantidade invalida para retirar do estoque de " + nome + ".");
            return false;
        }
        if (quantidadeRetirada > quantidade) {
            System.out.println("Estoque insuficiente de " + nome + ": tentativa de retirar "
                    + quantidadeRetirada + ", disponivel " + quantidade + ".");
            return false;
        }
        quantidade -= quantidadeRetirada;
        System.out.println(quantidadeRetirada + " unidades de " + nome + " retiradas. Estoque atual: " + quantidade + ".");
        return true;
    }

    public void mostrarEstoque() {
        System.out.println("Produto: " + nome + " - preco R$ " + preco + " - quantidade em estoque: " + quantidade);
    }

    @Override
    public String toString() {
        return "Produto [nome=" + nome + ", preco=" + preco + ", quantidade=" + quantidade + "]";
    }
}

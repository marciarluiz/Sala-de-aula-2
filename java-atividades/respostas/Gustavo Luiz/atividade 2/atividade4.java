public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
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
        this.preco = preco;
    }

    public double calcularDesconto() {
        return 0.0;
    }

    public double descontos() {
        return calcularDesconto();
    }

    public double calcularPrecoFinal() {
        return preco - calcularDesconto();
    }

    public void exibirDetalhes() {
        System.out.println("Produto: " + nome);
        System.out.printf("Preço original: R$ %.2f%n", preco);
        System.out.printf("Desconto: R$ %.2f%n", calcularDesconto());
        System.out.printf("Preço final: R$ %.2f%n", calcularPrecoFinal());
    }
}

public class SistemaProdutos {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Smartphone Galaxy", 2400.00, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Notebook Ultrabook", 4200.00, 24);

        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Arroz Integral 5kg", 28.00, "15/05/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Azeite de Oliva Extra Virgem", 46.00, "10/02/2027");

        eletronico1.exibirDetalhes();
        System.out.println();

        eletronico2.exibirDetalhes();
        System.out.println();

        alimento1.exibirDetalhes();
        System.out.println();

        alimento2.exibirDetalhes();
    }
}
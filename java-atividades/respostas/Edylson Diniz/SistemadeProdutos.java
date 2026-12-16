public class Produto {

    // Atributos
    private String nome;
    private double preco;
    private int quantidade;

    // Construtor
    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Getters e Setters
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

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    // Métodos
    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    // Desafio
    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            preco -= preco * (percentual / 100);
            System.out.println("Desconto de " + percentual + "% aplicado em " + nome + ".");
        } else {
            System.out.println("Percentual de desconto inválido.");
        }
    }

    public void exibirProduto() {
        System.out.println("Produto: " + nome);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.printf("Valor em estoque: R$ %.2f%n", calcularValorEstoque());
    }

    // Método main
    public static void main(String[] args) {
        Produto produto1 = new Produto("Notebook", 3500.00, 10);
        Produto produto2 = new Produto("Mouse", 80.00, 50);
        Produto produto3 = new Produto("Teclado", 150.00, 30);

        System.out.println("=== Produtos cadastrados ===\n");
        produto1.exibirProduto();
        System.out.println();
        produto2.exibirProduto();
        System.out.println();
        produto3.exibirProduto();

        System.out.println("\n=== Aplicando desconto (desafio) ===\n");
        produto1.aplicarDesconto(10);
        produto1.exibirProduto();
        System.out.println();
        produto2.aplicarDesconto(150); // teste: percentual inválido
    }
}

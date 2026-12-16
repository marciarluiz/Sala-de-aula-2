public class Produto {
    // Atributos da classe
    String nome;
    double preco;
    int quantidade;

    // 1. Construtor para inicializar os dados dos produtos
    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // 2. Método para calcular o valor total do estoque
    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    // DESAFIO: Método para aplicar desconto percentual ao preço
    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            double valorDesconto = preco * (percentual / 100.0);
            preco -= valorDesconto;
            System.out.println(">> Desconto de " + percentual + "% aplicado com sucesso em " + nome + "!");
        } else {
            System.out.println(">> Percentual de desconto inválido.");
        }
    }

    // 3. Método para exibir as informações do produto
    public void exibirProduto() {
        System.out.println("----------------------------------------");
        System.out.println("Produto: " + nome);
        System.out.println("Preço Unitário: R$ " + String.format("%.2f", preco));
        System.out.println("Quantidade em Estoque: " + quantidade);
        System.out.println("Valor Total em Estoque: R$ " + String.format("%.2f", calcularValorEstoque()));
        System.out.println("----------------------------------------");
    }

    // Método principal (main) para executar o sistema
    public static void main(String[] args) {
        // 4. Cadastrando três produtos diferentes utilizando o construtor
        Produto produto1 = new Produto("Notebook Gamer", 4500.00, 8);
        Produto produto2 = new Produto("Mouse sem Fio", 120.50, 30);
        Produto produto3 = new Produto("Monitor Ultrawide", 1800.00, 12);

        // Exibindo os dados iniciais dos produtos
        System.out.println("=== ESTOQUE INICIAL ===");
        produto1.exibirProduto();
        produto2.exibirProduto();
        produto3.exibirProduto();

        // Testando o DESAFIO: Aplicando um desconto de 15% no Notebook
        System.out.println("\n=== APLICANDO DESCONTO ===");
        produto1.aplicarDesconto(15.0);

        // Exibindo o produto após o desconto para conferir a atualização
        System.out.println("\n=== ESTOQUE ATUALIZADO (APÓS DESCONTO) ===");
        produto1.exibirProduto();
    }
}
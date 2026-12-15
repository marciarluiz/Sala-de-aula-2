class Produto {
    // Atributos
    String nome;
    double preco;
    int quantidade;

    // Construtor
    Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Métodos
    void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.quantidade += quantidade;
        } else {
            System.out.println("Erro: a quantidade a adicionar deve ser maior que zero.");
        }
    }

    void retirarEstoque(int quantidade) {
        // Regra: o estoque não pode ficar negativo
        if (quantidade <= 0) {
            System.out.println("Erro: a quantidade a retirar deve ser maior que zero.");
        } else if (quantidade > this.quantidade) {
            System.out.println("Erro: estoque insuficiente. Disponível: " + this.quantidade);
        } else {
            this.quantidade -= quantidade;
        }
    }

    void mostrarEstoque() {
        System.out.println("Produto: " + nome);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Quantidade em estoque: " + quantidade);
        System.out.println("-----------------------------");
    }
}

public class Atividade12 {
    public static void main(String[] args) {
        // 1 e 2. Dois produtos com informações diferentes
        Produto produto1 = new Produto("Caneta", 2.50, 100);
        Produto produto2 = new Produto("Caderno", 15.90, 20);

        System.out.println("=== Estoque inicial ===");
        produto1.mostrarEstoque();
        produto2.mostrarEstoque();

        // 3. Entradas e saídas de estoque
        System.out.println("=== Entrada e saída de estoque ===");

        System.out.println("Entrada de 50 unidades de Caneta.");
        produto1.adicionarEstoque(50);

        System.out.println("Saída de 30 unidades de Caneta.");
        produto1.retirarEstoque(30);

        System.out.println("Saída de 5 unidades de Caderno.");
        produto2.retirarEstoque(5);

        // Tentativa que deixaria o estoque negativo
        System.out.println("Tentando retirar 40 unidades de Caderno...");
        produto2.retirarEstoque(40);

        // 4. Estoque atualizado
        System.out.println("=== Estoque atualizado ===");
        produto1.mostrarEstoque();
        produto2.mostrarEstoque();
    }
}
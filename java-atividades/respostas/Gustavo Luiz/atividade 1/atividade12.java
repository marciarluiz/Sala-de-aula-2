class Produto {
    String nome;
    double preco;
    int quantidade;

    // Método para adicionar quantidade ao estoque
    public void adicionarEstoque(int qtd) {
        if (qtd > 0) {
            this.quantidade += qtd;
            System.out.println("-> Adicionado " + qtd + " unidades de " + this.nome + ".");
        } else {
            System.out.println("-> Quantidade inválida para adição.");
        }
    }

    // Método para retirar quantidade do estoque, impedindo valores negativos
    public void retirarEstoque(int qtd) {
        if (qtd > 0) {
            if (this.quantidade - qtd >= 0) {
                this.quantidade -= qtd;
                System.out.println("-> Retirado " + qtd + " unidades de " + this.nome + ".");
            } else {
                System.out.println("-> ERRO: Estoque insuficiente de " + this.nome + " para retirar " + qtd + " unidades! (Disponível: " + this.quantidade + ")");
            }
        } else {
            System.out.println("-> Quantidade inválida para retirada.");
        }
    }

    // Método para mostrar as informações e o estoque atualizado
    public void mostrarEstoque() {
        System.out.println("----------------------------------------");
        System.out.println("Produto: " + this.nome);
        System.out.println("Preço: R$ " + String.format("%.2f", this.preco));
        System.out.println("Quantidade em Estoque: " + this.quantidade + " unidades");
        System.out.println("----------------------------------------");
    }
}

public class ControleEstoque {
    public static void main(String[] args) {
        // 1 e 2. Criação dos objetos e atribuição de informações diferentes
        Produto produto1 = new Produto();
        produto1.nome = "Notebook Gamer";
        produto1.preco = 4500.00;
        produto1.quantidade = 10;

        Produto produto2 = new Produto();
        produto2.nome = "Mouse Sem Fio";
        produto2.preco = 120.50;
        produto2.quantidade = 25;

        // Exibindo o estoque inicial
        System.out.println("=== ESTOQUE INICIAL ===");
        produto1.mostrarEstoque();
        produto2.mostrarEstoque();

        // 3. Realizando operações de entrada e saída de estoque
        System.out.println("\n=== REALIZANDO MOVIMENTAÇÕES ===");
        produto1.adicionarEstoque(5);  // Adiciona 5 notebooks
        produto1.retirarEstoque(3);   // Retira 3 notebooks

        produto2.retirarEstoque(10);  // Retira 10 mouses
        produto2.adicionarEstoque(15); // Adiciona 15 mouses

        // Testando a regra: tentativa de retirar mais do que há em estoque
        System.out.println("\n=== TESTANDO VALIDAÇÃO DE ESTOQUE NEGATIVO ===");
        produto1.retirarEstoque(50);  // Tentativa inválida (excede o estoque atual)

        // 4. Utilizando o método mostrarEstoque() para apresentar os dados atualizados
        System.out.println("\n=== ESTOQUE ATUALIZADO ===");
        produto1.mostrarEstoque();
        produto2.mostrarEstoque();
    }
}
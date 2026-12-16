public class Produto {
    String nome;
    double preco;
    int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void adicionarEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida para entrada.");
            return;
        }
        this.quantidade += quantidade;
        System.out.println("Entrada de " + quantidade + " unidade(s) de " + nome + ".");
    }

    public void retirarEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida para saída.");
        } else if (quantidade > this.quantidade) {
            System.out.println("Estoque insuficiente de " + nome + ": tentou retirar "
                    + quantidade + ", disponível " + this.quantidade + ".");
        } else {
            this.quantidade -= quantidade;
            System.out.println("Saída de " + quantidade + " unidade(s) de " + nome + ".");
        }
    }

    public void mostrarEstoque() {
        System.out.printf("%s (R$ %.2f) | Em estoque: %d%n", nome, preco, quantidade);
    }

    public static void main(String[] args) {
        Produto p1 = new Produto("Caderno", 15.90, 50);
        Produto p2 = new Produto("Caneta", 3.50, 10);

        p1.mostrarEstoque();
        p2.mostrarEstoque();

        System.out.println();
        p1.adicionarEstoque(20);
        p1.retirarEstoque(30);
        p2.retirarEstoque(4);
        p2.retirarEstoque(20); // bloqueado: ficaria negativo

        System.out.println();
        p1.mostrarEstoque();
        p2.mostrarEstoque();
    }
}

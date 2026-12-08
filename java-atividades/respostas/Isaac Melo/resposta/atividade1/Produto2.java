public class Produto2 {
    String nome;
    double preco;
    int quantidade;

    void adicionarEstoque(int quantidade) {
        this.quantidade = this.quantidade + quantidade;
        System.out.println("Entrada de " + quantidade + " unidades de " + nome);
    }

    void retirarEstoque(int quantidade) {
        if (quantidade > this.quantidade) {
            System.out.println("Estoque insuficiente de " + nome + ": tentou retirar " + quantidade + ", mas só tem " + this.quantidade);
        } else {
            this.quantidade = this.quantidade - quantidade;
            System.out.println("Saída de " + quantidade + " unidades de " + nome);
        }
    }

    void mostrarEstoque() {
        System.out.println(nome + " - estoque: " + quantidade + " unidades");
    }

    public static void main(String[] args) {
        Produto2 produto1 = new Produto2();
        produto1.nome = "Arroz";
        produto1.preco = 25.0;
        produto1.quantidade = 50;

        Produto2 produto2 = new Produto2();
        produto2.nome = "Feijão";
        produto2.preco = 8.5;
        produto2.quantidade = 30;

        produto1.mostrarEstoque();
        produto2.mostrarEstoque();

        produto1.adicionarEstoque(20);
        produto1.retirarEstoque(10);
        produto2.retirarEstoque(100);

        produto1.mostrarEstoque();
        produto2.mostrarEstoque();
    }
}
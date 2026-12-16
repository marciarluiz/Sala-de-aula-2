
class Produto {
    String nome;
    double preco;
    int quantidade;

    void adicionarEstoque(int valor) {
        quantidade = quantidade + valor;
    }

    void retirarEstoque(int valor) {
        if (valor <= quantidade) {
            quantidade = quantidade - valor;
        } else {
            System.out.println("Estoque insuficiente!");
        }
    }

    void mostrarEstoque() {
        System.out.println("Produto: " + nome);
        System.out.println("Preco: R$ " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("----------------");
    }
}

public class Atividade12 {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        produto1.nome = "Mouse";
        produto1.preco = 50;
        produto1.quantidade = 10;

        Produto produto2 = new Produto();
        produto2.nome = "Teclado";
        produto2.preco = 100;
        produto2.quantidade = 5;

        produto1.adicionarEstoque(5);
        produto1.retirarEstoque(3);

        produto2.adicionarEstoque(2);
        produto2.retirarEstoque(1);

        produto1.mostrarEstoque();
        produto2.mostrarEstoque();
    }
}

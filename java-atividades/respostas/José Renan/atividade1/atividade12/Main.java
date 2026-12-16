public class Main {
    public static void main(String[] args) {
        Produto impressora = new Produto("Impressora", 1200.00, 10);
        Produto papel = new Produto("Papel A4 (resma)", 32.00, 40);
        impressora.mostrarEstoque();
        papel.mostrarEstoque();
        impressora.adicionarEstoque(4);
        impressora.retirarEstoque(3);
        impressora.retirarEstoque(50);
        papel.retirarEstoque(15);
        impressora.mostrarEstoque();
        papel.mostrarEstoque();
    }
}

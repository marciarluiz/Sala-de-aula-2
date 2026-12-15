public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Notebook", 3500.00, 5);
        Produto p2 = new Produto("Mouse", 80.00, 20);

        p1.mostrarEstoque();
        p2.mostrarEstoque();

        p1.adicionarEstoque(3);
        p1.retirarEstoque(2);
        p1.retirarEstoque(100);

        p2.retirarEstoque(5);

        p1.mostrarEstoque();
        p2.mostrarEstoque();
    }
}

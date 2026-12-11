public class Main {
    public static void main(String[] args) {
        Produto a = new Produto("Arroz", 6, 20);
        Produto b = new Produto("Feijão", 8, 15);
        a.adicionarEstoque(5); a.retirarEstoque(10); a.mostrarEstoque();
        b.adicionarEstoque(3); b.retirarEstoque(30); b.retirarEstoque(4); b.mostrarEstoque();
    }
}

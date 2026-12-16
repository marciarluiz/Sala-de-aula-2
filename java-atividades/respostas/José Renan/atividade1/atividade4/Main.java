public class Main {
    public static void main(String[] args) {
        Produto monitor = new Produto("Monitor 24 polegadas", 950.00, 8);
        Produto cadeira = new Produto("Cadeira de escritório", 620.00, 12);
        Produto fone = new Produto("Fone Bluetooth", 210.00, 25);
        monitor.exibirProduto();
        cadeira.exibirProduto();
        fone.exibirProduto();
        monitor.aplicarDesconto(15);
        monitor.exibirProduto();
    }
}

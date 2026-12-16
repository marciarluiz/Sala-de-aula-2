/*
 * Atividade 4 - Dois eletrônicos e dois alimentos em promoção.
 */
public class Main {
    public static void main(String[] args) {
        ProdutoEletronico fone = new ProdutoEletronico("Fone de ouvido Bluetooth", 349.90, 18);
        ProdutoEletronico monitor = new ProdutoEletronico("Monitor de 27 polegadas", 1299.00, 36);
        ProdutoAlimenticio azeite = new ProdutoAlimenticio("Azeite de oliva 500ml", 39.90, "15/03/2028");
        ProdutoAlimenticio chocolate = new ProdutoAlimenticio("Barra de chocolate 90g", 12.50, "01/11/2027");

        fone.exibirProduto();
        monitor.exibirProduto();
        azeite.exibirProduto();
        chocolate.exibirProduto();
    }
}

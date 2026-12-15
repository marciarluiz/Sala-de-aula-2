package atividadee4;

public class Main {
    public static void main(String[] args) {

        // Criando dois produtos eletrônicos
        ProdutoEletronico eletronico1 =
                new ProdutoEletronico("Notebook", 3500.00, 12);

        ProdutoEletronico eletronico2 =
                new ProdutoEletronico("Celular", 2000.00, 24);

        // Criando dois produtos alimentícios
        ProdutoAlimenticio alimento1 =
                new ProdutoAlimenticio("Arroz", 30.00, "12/2027");

        ProdutoAlimenticio alimento2 =
                new ProdutoAlimenticio("Leite", 8.00, "12/2026");

        // Exibindo o primeiro eletrônico
        System.out.println("===== PRODUTO ELETRÔNICO 1 =====");
        System.out.println("Nome: " + eletronico1.getNome());
        System.out.println("Preço original: R$ " + eletronico1.getPreco());
        System.out.println("Garantia: " + eletronico1.getGarantiaMeses() + " meses");
        System.out.println("Desconto: R$ " + eletronico1.calcularDesconto());
        System.out.println("Preço final: R$ " +
                (eletronico1.getPreco() - eletronico1.calcularDesconto()));

        // Exibindo o segundo eletrônico
        System.out.println("\n===== PRODUTO ELETRÔNICO 2 =====");
        System.out.println("Nome: " + eletronico2.getNome());
        System.out.println("Preço original: R$ " + eletronico2.getPreco());
        System.out.println("Garantia: " + eletronico2.getGarantiaMeses() + " meses");
        System.out.println("Desconto: R$ " + eletronico2.calcularDesconto());
        System.out.println("Preço final: R$ " +
                (eletronico2.getPreco() - eletronico2.calcularDesconto()));

        // Exibindo o primeiro alimento
        System.out.println("\n===== PRODUTO ALIMENTÍCIO 1 =====");
        System.out.println("Nome: " + alimento1.getNome());
        System.out.println("Preço original: R$ " + alimento1.getPreco());
        System.out.println("Validade: " + alimento1.getValidade());
        System.out.println("Desconto: R$ " + alimento1.calcularDesconto());
        System.out.println("Preço final: R$ " +
                (alimento1.getPreco() - alimento1.calcularDesconto()));

        // Exibindo o segundo alimento
        System.out.println("\n===== PRODUTO ALIMENTÍCIO 2 =====");
        System.out.println("Nome: " + alimento2.getNome());
        System.out.println("Preço original: R$ " + alimento2.getPreco());
        System.out.println("Validade: " + alimento2.getValidade());
        System.out.println("Desconto: R$ " + alimento2.calcularDesconto());
        System.out.println("Preço final: R$ " +
                (alimento2.getPreco() - alimento2.calcularDesconto()));
    }
}
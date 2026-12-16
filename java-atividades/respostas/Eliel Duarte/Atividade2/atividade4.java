// ===== Main.java =====
class Main {
    public static void main(String[] args) {
        ProdutoEletronico notebook = new ProdutoEletronico("Notebook", 3500.00, 12);
        ProdutoEletronico fone = new ProdutoEletronico("Fone Bluetooth", 250.00, 6);
        ProdutoAlimenticio arroz = new ProdutoAlimenticio("Arroz 5kg", 30.00, "10/12/2027");
        ProdutoAlimenticio leite = new ProdutoAlimenticio("Leite 1L", 6.50, "15/03/2027");

        notebook.exibirProduto();
        System.out.println();
        fone.exibirProduto();
        System.out.println();
        arroz.exibirProduto();
        System.out.println();
        leite.exibirProduto();
    }
}

// ===== Produto.java =====
class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double calcularDesconto() {
        return 0.0;
    }

    public void exibirProduto() {
        double desconto = calcularDesconto();
        System.out.println("Nome: " + nome);
        System.out.println("Preço original: R$ " + String.format("%.2f", preco));
        System.out.println("Desconto: R$ " + String.format("%.2f", desconto));
        System.out.println("Preço final: R$ " + String.format("%.2f", preco - desconto));
    }
}

// ===== ProdutoAlimenticio.java =====
class ProdutoAlimenticio extends Produto {
    private String dataValidade;

    public ProdutoAlimenticio(String nome, double preco, String dataValidade) {
        super(nome, preco);
        this.dataValidade = dataValidade;
    }

    public String getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(String dataValidade) {
        this.dataValidade = dataValidade;
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.05;
    }

    @Override
    public void exibirProduto() {
        super.exibirProduto();
        System.out.println("Validade: " + dataValidade);
    }
}

// ===== ProdutoEletronico.java =====
class ProdutoEletronico extends Produto {
    private int garantiaMeses;

    public ProdutoEletronico(String nome, double preco, int garantiaMeses) {
        super(nome, preco);
        this.garantiaMeses = garantiaMeses;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.10;
    }

    @Override
    public void exibirProduto() {
        super.exibirProduto();
        System.out.println("Garantia: " + garantiaMeses + " meses");
    }
}

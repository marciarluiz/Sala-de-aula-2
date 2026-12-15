public class ProdutoAlimenticio extends Produto{
    private int dataValidade;

    public ProdutoAlimenticio(String nome, int preco, int dataValidade){
        super(nome,preco);
        this.dataValidade = dataValidade;
    }

    @Override
    public void exibirProduto(){
        super.exibirProduto();
        System.out.println("Data de validade em meses : "+ dataValidade);
    }

    @Override 
    public void calcularDesconto(){
        double preco = getPreco();
        double desconto = preco * 0.05;
        System.out.println("O valor do descontado fica : " + (preco - desconto));
    }
}
public class ProdutoEletronico extends Produto{
    private int garantiaMeses;

    public ProdutoEletronico(String nome, int preco, int garantiaMeses){
        super(nome,preco);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public void exibirProduto(){
        super.exibirProduto();
        System.out.println("Garantia em Meses : "+ garantiaMeses);
    }

    @Override 
    public void calcularDesconto(){
        double preco = getPreco();
        double desconto = preco * 0.1;
        System.out.println("O valor do descontado fica : " + (preco - desconto));
    }
}

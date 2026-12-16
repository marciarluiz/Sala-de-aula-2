public class Produto{
    private String nome; 
    private int preco;

    public Produto(String nome, int preco){
        this.nome = nome;
        this.preco = preco;
    }

    public void calcularDesconto(){
        System.out.println("...");
    }

    public void exibirProduto(){
        System.out.println("Nome : "+ nome);
        System.out.println("Preço : "+ preco);
    }

    public double getPreco(){
        return preco;
    }
}
public class Produto {
    public String nome;
    public double preco;
    public int quantidade;

    public Produto(String nome, double preco, int quantidade){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void calcularEstoque(){
        double valorEstoque = this.quantidade * this.preco;
        System.out.println("O valor do estoque é : " + valorEstoque);
    }
    public void exibirProduto(){
        System.out.println("Nome : "+ this.nome);
        System.out.println("Preco : "+ this.preco);
        System.out.println("Quantidade : "+ this.quantidade);
    }

    public void darDesconto(double desconto){
        System.out.println("O desconto é de " + desconto + "%");
        double descontoReal = desconto / 100;
        System.out.println("Preço normal :" + this.preco);
        System.out.println("Preço descontado :" +  (this.preco - (this.preco * descontoReal)));
    }
}

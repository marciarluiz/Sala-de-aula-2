public class Produto2 {
    public String nome;
    public double preco;
    public int quantidade;

    public void adicionarEstoque(int quantidadeAdicionar){
        quantidade += quantidadeAdicionar;
        System.out.println(quantidade);
    }

    public void retirarEstoque(int quantidaderemover){
        if(quantidaderemover > quantidade){
            System.out.println("O estoque não possui essa quantidade de items");
        }else{
            quantidade -= quantidaderemover;
            System.out.println(quantidade);
        }
    }

    public void mostrarEstoque(){
        System.out.println(quantidade);
    }
    
}
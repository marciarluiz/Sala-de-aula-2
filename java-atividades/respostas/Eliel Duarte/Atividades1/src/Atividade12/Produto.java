package Atividade12;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;


    public Produto ( String nome, double preco, int quantidade) {
    this.nome = nome;
    this.preco = preco;
    this.quantidade = quantidade;

}
public int adicionarEstoque(int quantidade){
    if (quantidade >= 0){
        this.quantidade += quantidade;
    }
    return this.quantidade;
}
public int removerEstoque(int quantidade){
        if (quantidade > 0 && quantidade <= this.quantidade){
            this.quantidade -= quantidade;
        }
        return this.quantidade;
}

    public String mostrarEstoque() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", preco=" + preco +
                ", quantidade=" + quantidade +
                '}';
    }
}
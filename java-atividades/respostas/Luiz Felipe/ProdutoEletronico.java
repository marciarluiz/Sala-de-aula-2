package atividade2.exercicio4;

public class ProdutoEletronico extends Produto {

    public ProdutoEletronico(String nome, double preco, int garantiaMeses) {
        super(nome, preco);
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.10;
    }
}
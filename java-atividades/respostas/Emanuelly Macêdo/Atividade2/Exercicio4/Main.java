package Atividade2.Exercicio4;

public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 =
                new ProdutoEletronico("Celular", 1500, 12);

        ProdutoEletronico eletronico2 =
                new ProdutoEletronico("Notebook", 3000, 24);

        ProdutoAlimenticio alimento1 =
                new ProdutoAlimenticio("Arroz", 30, "10/12/2026");

        ProdutoAlimenticio alimento2 =
                new ProdutoAlimenticio("Feijão", 12, "15/12/2026");

        eletronico1.exibirPrecos();
        eletronico2.exibirPrecos();

        alimento1.exibirPrecos();
        alimento2.exibirPrecos();
    }
}

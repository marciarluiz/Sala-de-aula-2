package Atividade2.Exercicio2;

public class Gato extends Animal {
    private String cor;

    public Gato(String nome, int idade, String cor) {
        super(nome, idade);
        this.cor = cor;
    }

    @Override
    public void emitirSom() {
        System.out.println("Miau!");
    }
}

package Atividade_02;

public class Cachorro extends Animal {

    private String raca;

    // Construtor
    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade);
        this.raca = raca;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    // Sobrescrita do método emitirSom
    @Override
    public void emitirSom() {
        System.out.println("Au au!");
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Raça: " + raca);
    }
}

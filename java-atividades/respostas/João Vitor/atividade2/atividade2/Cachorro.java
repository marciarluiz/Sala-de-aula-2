/*
 * Atividade 2 - Cachorro, subclasse de Animal.
 */
public class Cachorro extends Animal {
    private String raca;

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

    @Override
    public void emitirSom() {
        System.out.println("Au au!");
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("   É um cachorro da raça " + raca + ".");
    }
}

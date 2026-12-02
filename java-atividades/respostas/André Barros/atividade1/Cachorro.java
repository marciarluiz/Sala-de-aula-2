public class Cachorro {
    private String nome, raca;
    private int idade;
    public Cachorro(String nome, String raca, int idade) { this.nome = nome; this.raca = raca; this.idade = idade; }
    public void latir() { System.out.println(nome + ": Au au!"); }
    public void brincar() { System.out.println(nome + " foi brincar."); }
    public void exibirDados() { System.out.printf("%s, %s, %d anos%n", nome, raca, idade); }
    public static void main(String[] args) {
        Cachorro a = new Cachorro("Luna", "Vira-lata", 3);
        Cachorro b = new Cachorro("Thor", "Labrador", 5);
        Cachorro c = new Cachorro("Nina", "Poodle", 2);
        a.exibirDados(); a.latir(); a.brincar(); b.exibirDados(); b.latir(); b.brincar(); c.exibirDados(); c.latir(); c.brincar();
    }
}

class Animal {
    private String nome; private int idade;
    public Animal(String nome, int idade) { this.nome = nome; this.idade = idade; }
    public void emitirSom() { System.out.println("Som de animal"); }
    public void exibirDados() { System.out.printf("%s, %d anos%n", nome, idade); }
}
class Cachorro extends Animal {
    private String raca;
    public Cachorro(String nome, int idade, String raca) { super(nome, idade); this.raca = raca; }
    @Override public void emitirSom() { System.out.println("Au au!"); }
    @Override public void exibirDados() { super.exibirDados(); System.out.println("Raça: " + raca); }
}
class Gato extends Animal {
    private String cor;
    public Gato(String nome, int idade, String cor) { super(nome, idade); this.cor = cor; }
    @Override public void emitirSom() { System.out.println("Miau!"); }
    @Override public void exibirDados() { super.exibirDados(); System.out.println("Cor: " + cor); }
}
public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Bidu", 4, "caramelo");
        Gato gato = new Gato("Mimi", 2, "cinza");
        cachorro.exibirDados(); cachorro.emitirSom(); gato.exibirDados(); gato.emitirSom();
    }
}

public class Cachorro {
    private String nome;
    private String raca;
    private int idade;

    public Cachorro(String nome, String raca, int idade) {
        this.nome = nome;
        this.raca = raca;
        this.idade = idade;
    }

    public void latir() {
        System.out.println(nome + " latiu: Au au!");
    }

    public void brincar() {
        System.out.println(nome + " saiu correndo atrás da bolinha.");
    }

    public void exibirDados() {
        System.out.printf("%s, %s, %d ano(s)%n", nome, raca, idade);
    }
}

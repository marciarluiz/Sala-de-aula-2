public class Cachorro {
    private String nome;
    private String raca;
    private int idade;

    public Cachorro(String nome, String raca, int idade) {
        this.nome = nome;
        this.raca = raca;
        this.idade = idade;
    }

    public void latir() { System.out.println(nome + ": Au au!"); }

    public void brincar() { System.out.println(nome + " está brincando"); }

    public void exibirDados() { System.out.println("nome: " + nome + " | " + "raca: " + raca + " | " + "idade: " + idade); }
}

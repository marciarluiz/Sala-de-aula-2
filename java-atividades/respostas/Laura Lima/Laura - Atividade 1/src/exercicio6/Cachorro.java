package exercicio6;
public class Cachorro {
    String nome;
    String raca;
    int idade;

    public void latir() {
        System.out.println(nome + " diz: Au au!");
    }

    public void brincar() {
        System.out.println(nome + " está correndo e brincando!");
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome + " | Raça: " + raca + " | Idade: " + idade + " anos");
    }
}
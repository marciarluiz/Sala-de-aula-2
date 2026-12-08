public class Cachorro{
    public String nome;
    public String raca;
    public int idade;

    public void exibirDados(){
        System.out.println("Nome : "+ nome);
        System.out.println("Raca : "+ raca);
        System.out.println("Idade : "+ idade);
    }

    public void brincar(){
        System.out.println("O cachorro : "+ nome + " brincou !");
    }

    public void latir(){
        System.out.println("O cachorro : "+ nome + " latiu !");
        System.out.println("Au au au!");
    }

}
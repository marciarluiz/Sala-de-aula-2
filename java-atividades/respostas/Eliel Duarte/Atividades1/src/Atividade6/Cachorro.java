package Atividade6;

public class Cachorro {

    private String nome;
    private String raca;
    private int idade;

    public Cachorro(String nome, String raca, int idade){
        this.nome= nome;
        this.raca= raca;
        this.idade= idade;
    }
    public void latir(){
        System.out.println("AuAuu");
    }
    public void brincar(){
        System.out.println("Você brincou com o cachorro "+ nome);
    }
    public void exibirDados(){
        System.out.println("O nome do cachorro é " +nome);
        System.out.println("A raça é "+ raca);
        System.out.println("Ele tem " + idade +  " anos de idade");
    }
}

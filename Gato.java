public class Gato extends Animal{
    private String raca;
    private String cor;


    public Gato(String nome, int idade, String raca, String cor){
        super(nome, idade);
        this.raca = raca;
        this.cor = cor;
    }

    @Override 
    public void emitirSom(){
        System.out.println("Miau Miau!");
    }

    @Override 
    public void exibirDados(){
        super.exibirDados();
        System.out.println("Raça : "+ raca);
        System.out.println("Cor : "+ cor);
    }

}

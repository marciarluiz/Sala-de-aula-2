public class Bicicleta extends Transporte{
    
    private String tipo;

    public Bicicleta(String modelo, int capacidadePassageiros, String tipo){
        super(modelo,capacidadePassageiros);
        this.tipo = tipo;
    }

    @Override 
    public void mover(){
        System.out.println("A bicicleta está se movendo!");
    }

    @Override 
    public void exibirInformacoes(){
        super.exibirInformacoes();
        System.out.println("Tipo da Bicicleta : " + tipo);
    }
}
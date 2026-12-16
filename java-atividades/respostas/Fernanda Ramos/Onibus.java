public class Onibus extends Transporte{
    
    private double tarifa;

    public Onibus(String modelo, int capacidadePassageiros, double tarifa){
        super(modelo,capacidadePassageiros);
        this.tarifa = tarifa;
    }

    @Override 
    public void mover(){
        System.out.println("O Onibus está se movendo!");
    }

    @Override 
    public void exibirInformacoes(){
        super.exibirInformacoes();
        System.out.println("Tarifa do Onibus : " + tarifa);
    }
}

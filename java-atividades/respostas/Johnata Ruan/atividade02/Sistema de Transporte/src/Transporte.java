public abstract class Transporte {
    private String modelo;
    private int capacidadePassageiros;

    public Transporte(String modelo, int capacidadePassageiros){
        this.modelo = modelo;
        this.capacidadePassageiros = capacidadePassageiros;
    }

    public abstract void mover();

    public void exibirInformacoes(){
        System.out.println("Marca : " + modelo);
        System.out.println("Capacidade de passageiros : " + capacidadePassageiros);
    }

}

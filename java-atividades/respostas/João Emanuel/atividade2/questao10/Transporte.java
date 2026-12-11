public class Transporte {
    private String modelo;
    private int capacidadePassageiros;

    public Transporte(String modelo, int capacidadePassageiros) {
        this.modelo = modelo;
        this.capacidadePassageiros = capacidadePassageiros;
    }

    public void mover() { System.out.println("Transporte em movimento"); }

    public void exibirInformacoes() { System.out.println("modelo: " + modelo + " | " + "capacidadePassageiros: " + capacidadePassageiros); }
}

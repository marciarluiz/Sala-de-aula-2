package Atividade_10;

public class Transporte {

    private String modelo;
    private int capacidadePassageiros;

    // Construtor
    public Transporte(String modelo, int capacidadePassageiros) {
        this.modelo = modelo;
        this.capacidadePassageiros = capacidadePassageiros;
    }

    // Getters e setters
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCapacidadePassageiros() {
        return capacidadePassageiros;
    }

    public void setCapacidadePassageiros(int capacidadePassageiros) {
        this.capacidadePassageiros = capacidadePassageiros;
    }

    // Método mover
    public void mover() {
        System.out.println("Transporte em movimento");
    }

    // Método para exibir informações
    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Capacidade de passageiros: "
                + capacidadePassageiros);
    }
}

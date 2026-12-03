package Atividade_09;

public class Dispositivo {

    private String marca;
    private boolean ligado;

    // Construtor
    public Dispositivo(String marca) {
        this.marca = marca;
        this.ligado = false;
    }

    // Getters e setter
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public boolean isLigado() {
        return ligado;
    }

    // Método para ligar
    public void ligar() {
        ligado = true;
    }

    // Método para desligar
    public void desligar() {
        ligado = false;
        System.out.println("Dispositivo desligado!");
    }

    // Método para exibir estado
    public void exibirEstado() {
        System.out.println("Marca: " + marca);

        if (ligado) {
            System.out.println("Estado: Ligado");
        } else {
            System.out.println("Estado: Desligado");
        }
    }
}

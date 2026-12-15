package Celular;
public class Celular {

    // Atributos
    String marca;
    String modelo;
    int bateria;

    // Construtor
    public Celular() {
        this.marca = " ";
        this.modelo = " ";
        this.bateria = 0;
    }

    // Método ligar
    public void ligar() {
        if (bateria > 0) {
            System.out.println("O celular está ligado!");
        } else {
            System.out.println("Bateria descarregada! Carregue o celular.");
        }
    }

    // Método exibirInformacoes
    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
    }

    // Método carregarBateria
    public void carregarBateria() {
        bateria = 100;
        System.out.println("Celular carregado com sucesso!");
    }
}

package atividade05;

public class Celular {
    private String marca;
    private String modelo;
    private int bateria; // porcentagem de 0 a 100
    private boolean ligado;

    public Celular(String marca, String modelo, int bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
        this.ligado = false;
    }

    public void ligar() {
        if (bateria == 0) {
            System.out.println(modelo + " está sem bateria e não pode ser ligado.");
        } else {
            ligado = true;
            System.out.println(modelo + " foi ligado.");
        }
    }

    public void carregarBateria() {
        System.out.println("Carregando " + modelo + "...");
        while (bateria < 100) {
            bateria = Math.min(bateria + 10, 100);
            System.out.println("Bateria: " + bateria + "%");
        }
        System.out.println(modelo + " totalmente carregado.");
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
        System.out.println("Ligado: " + (ligado ? "sim" : "não"));
        System.out.println("-----");
    }
}

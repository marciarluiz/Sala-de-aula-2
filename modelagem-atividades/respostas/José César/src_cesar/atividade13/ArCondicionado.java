package atividade13;

public class ArCondicionado {
    private String marca;
    private int temperatura;
    private boolean ligado;

    public ArCondicionado(String marca, int temperatura) {
        this.marca = marca;
        this.temperatura = temperatura;
        this.ligado = false;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado desligado.");
    }

    public void aumentarTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho antes de ajustar a temperatura.");
        } else if (temperatura >= 30) {
            System.out.println("Temperatura já está no máximo (30 °C).");
        } else {
            temperatura++;
            System.out.println("Temperatura: " + temperatura + " °C");
        }
    }

    public void diminuirTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho antes de ajustar a temperatura.");
        } else if (temperatura <= 16) {
            System.out.println("Temperatura já está no mínimo (16 °C).");
        } else {
            temperatura--;
            System.out.println("Temperatura: " + temperatura + " °C");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Temperatura: " + temperatura + " °C");
        System.out.println("Ligado: " + (ligado ? "sim" : "não"));
        System.out.println("-----");
    }
}

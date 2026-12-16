package atividade13;

public class ArCondicionado {
    String marca;
    int temperatura;
    boolean ligado;

    void ligar() {
        if (ligado) {
            System.out.println("O ar-condicionado já está ligado.");
        } else {
            ligado = true;
            System.out.println("Ar-condicionado ligado.");
        }
    }

    void desligar() {
        if (!ligado) {
            System.out.println("O ar-condicionado já está desligado.");
        } else {
            ligado = false;
            System.out.println("Ar-condicionado desligado.");
        }
    }

    void aumentarTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho primeiro.");
        } else if (temperatura < 30) {
            temperatura++;
            System.out.println("Temperatura: " + temperatura + " °C");
        } else {
            System.out.println("Temperatura já está no máximo (30 °C).");
        }
    }

    void diminuirTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho primeiro.");
        } else if (temperatura > 16) {
            temperatura--;
            System.out.println("Temperatura: " + temperatura + " °C");
        } else {
            System.out.println("Temperatura já está no mínimo (16 °C).");
        }
    }

    void exibirEstado() {
        System.out.println("Marca: " + marca);
        System.out.println("Temperatura: " + temperatura + " °C");
        System.out.println("Ligado: " + (ligado ? "Sim" : "Não"));
        System.out.println("--------------------");
    }
}

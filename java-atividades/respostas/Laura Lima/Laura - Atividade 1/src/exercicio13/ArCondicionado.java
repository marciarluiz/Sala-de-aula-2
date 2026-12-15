package exercicio13;

public class ArCondicionado {
    String marca;
    int temperatura;
    boolean ligado;

    public void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado " + marca + " ligado. Temperatura atual: " + temperatura + " °C.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado " + marca + " desligado.");
    }

    public void aumentarTemperatura() {
        if (temperatura < 30) {
            temperatura++;
            System.out.println("Temperatura aumentada para: " + temperatura + " °C.");
        } else {
            System.out.println("Aviso: A temperatura já está no limite máximo (30 °C).");
        }
    }

    public void diminuirTemperatura() {
        if (temperatura > 16) {
            temperatura--;
            System.out.println("Temperatura diminuída para: " + temperatura + " °C.");
        } else {
            System.out.println("Aviso: A temperatura já está no limite mínimo (16 °C).");
        }
    }
}
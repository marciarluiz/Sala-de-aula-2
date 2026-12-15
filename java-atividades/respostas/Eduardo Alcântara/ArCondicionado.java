class ArCondicionado {
    String marca;
    int temperatura;
    boolean ligado;

    void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado " + marca + " ligado.");
    }

    void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado " + marca + " desligado.");
    }

    void aumentarTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho antes de alterar a temperatura.");
        } else if (temperatura < 30) {
            temperatura++;
            System.out.println("Temperatura: " + temperatura + " °C");
        } else {
            System.out.println("Temperatura máxima (30 °C) atingida.");
        }
    }

    void diminuirTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho antes de alterar a temperatura.");
        } else if (temperatura > 16) {
            temperatura--;
            System.out.println("Temperatura: " + temperatura + " °C");
        } else {
            System.out.println("Temperatura mínima (16 °C) atingida.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado();
        ar.marca = "Consul";
        ar.temperatura = 29;
        ar.ligado = false;

        ar.aumentarTemperatura();   // desligado
        ar.ligar();
        ar.aumentarTemperatura();   // 30
        ar.aumentarTemperatura();   // limite
        ar.temperatura = 17;
        ar.diminuirTemperatura();   // 16
        ar.diminuirTemperatura();   // limite
        ar.desligar();
    }
}

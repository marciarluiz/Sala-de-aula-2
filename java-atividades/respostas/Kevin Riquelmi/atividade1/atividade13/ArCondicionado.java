public class ArCondicionado {
    String marca;
    int temperatura;
    boolean ligado;

    ArCondicionado(String marca, int temperatura) {
        this.marca = marca;
        this.temperatura = temperatura;
        this.ligado = false;
    }

    void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado ligado! Temperatura: " + temperatura + "°C");
    }

    void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado desligado!");
    }

    void aumentarTemperatura() {
        if (temperatura < 30) {
            temperatura++;
            System.out.println("Temperatura: " + temperatura + "°C");
        } else {
            System.out.println("Temperatura já está no máximo (30°C)!");
        }
    }

    void diminuirTemperatura() {
        if (temperatura > 16) {
            temperatura--;
            System.out.println("Temperatura: " + temperatura + "°C");
        } else {
            System.out.println("Temperatura já está no mínimo (16°C)!");
        }
    }
}

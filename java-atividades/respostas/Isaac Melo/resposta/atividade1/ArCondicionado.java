public class ArCondicionado {
    String marca;
    int temperatura;
    boolean ligado;

    void ligar() {
        ligado = true;
        System.out.println(marca + " ligado!");
    }

    void desligar() {
        ligado = false;
        System.out.println(marca + " desligado!");
    }

    void aumentarTemperatura() {
        if (temperatura < 30) {
            temperatura++;
        } else {
            System.out.println("Temperatura máxima (30°C) atingida!");
        }
    }

    void diminuirTemperatura() {
        if (temperatura > 16) {
            temperatura--;
        } else {
            System.out.println("Temperatura mínima (16°C) atingida!");
        }
    }

    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado();
        ar.marca = "LG";
        ar.temperatura = 24;
        ar.ligado = false;

        ar.ligar();
        System.out.println("Temperatura: " + ar.temperatura);

        ar.aumentarTemperatura();
        System.out.println("Temperatura: " + ar.temperatura);

        ar.diminuirTemperatura();
        System.out.println("Temperatura: " + ar.temperatura);

        ar.temperatura = 30;
        ar.aumentarTemperatura();
        System.out.println("Temperatura: " + ar.temperatura);

        ar.temperatura = 16;
        ar.diminuirTemperatura();
        System.out.println("Temperatura: " + ar.temperatura);

        ar.desligar();
    }
}
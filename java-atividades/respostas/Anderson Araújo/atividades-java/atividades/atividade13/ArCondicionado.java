public class ArCondicionado {
    static final int TEMP_MIN = 16;
    static final int TEMP_MAX = 30;

    String marca;
    int temperatura;
    boolean ligado;

    public ArCondicionado(String marca, int temperatura) {
        this.marca = marca;
        this.temperatura = Math.max(TEMP_MIN, Math.min(TEMP_MAX, temperatura));
        this.ligado = false;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado " + marca + " ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado " + marca + " desligado.");
    }

    public void aumentarTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho primeiro.");
        } else if (temperatura >= TEMP_MAX) {
            System.out.println("Temperatura já está no máximo (" + TEMP_MAX + " °C).");
        } else {
            temperatura++;
            System.out.println("Temperatura: " + temperatura + " °C");
        }
    }

    public void diminuirTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho primeiro.");
        } else if (temperatura <= TEMP_MIN) {
            System.out.println("Temperatura já está no mínimo (" + TEMP_MIN + " °C).");
        } else {
            temperatura--;
            System.out.println("Temperatura: " + temperatura + " °C");
        }
    }

    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado("Samsung", 24);

        ar.aumentarTemperatura(); // bloqueado: desligado
        ar.ligar();

        System.out.println("\nAumentando a temperatura:");
        for (int i = 0; i < 8; i++) {
            ar.aumentarTemperatura(); // 24 -> 30 e depois bloqueia
        }

        System.out.println("\nDiminuindo a temperatura:");
        for (int i = 0; i < 16; i++) {
            ar.diminuirTemperatura(); // 30 -> 16 e depois bloqueia
        }

        System.out.println();
        ar.desligar();
    }
}

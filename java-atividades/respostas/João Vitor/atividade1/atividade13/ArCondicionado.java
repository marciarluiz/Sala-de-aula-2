// Atividade 13 - ar-condicionado com temperatura entre 16 e 30 graus
public class ArCondicionado {
    String marca;
    int temperatura;
    boolean ligado;

    ArCondicionado(String marca, int temperatura) {
        this.marca = marca;
        this.temperatura = Math.max(16, Math.min(30, temperatura));
        this.ligado = false;
    }

    void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado " + marca + " ligado a " + temperatura + "°C.");
    }

    void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado " + marca + " desligado. Até logo!");
    }

    void aumentarTemperatura() {
        if (temperatura < 30) {
            temperatura++;
            System.out.println("Temperatura subiu para " + temperatura + "°C.");
        } else {
            System.out.println("Não passa de 30°C: esse é o teto do aparelho.");
        }
    }

    void diminuirTemperatura() {
        if (temperatura > 16) {
            temperatura--;
            System.out.println("Temperatura desceu para " + temperatura + "°C.");
        } else {
            System.out.println("Não desce de 16°C: esse é o piso do aparelho.");
        }
    }
}

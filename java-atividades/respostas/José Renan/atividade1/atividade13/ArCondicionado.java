public class ArCondicionado {
    private String marca;
    private int temperatura;
    private boolean ligado;

    public ArCondicionado(String marca, int temperatura) {
        this.marca = marca;
        this.temperatura = Math.max(16, Math.min(30, temperatura));
        this.ligado = false;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Ar " + marca + " ligado em " + temperatura + "°C.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Ar " + marca + " desligado.");
    }

    public void aumentarTemperatura() {
        if (temperatura < 30) {
            temperatura++;
            System.out.println("Ajustado para " + temperatura + "°C.");
        } else {
            System.out.println("30°C é o limite máximo do aparelho.");
        }
    }

    public void diminuirTemperatura() {
        if (temperatura > 16) {
            temperatura--;
            System.out.println("Ajustado para " + temperatura + "°C.");
        } else {
            System.out.println("16°C é o limite mínimo do aparelho.");
        }
    }
}

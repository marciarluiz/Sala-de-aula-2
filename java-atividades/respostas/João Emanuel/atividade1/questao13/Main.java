public class Main {
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado("Midea", 17, false);
        ar.ligar(); ar.diminuirTemperatura(); ar.diminuirTemperatura(); ar.exibirEstado();
        ar.aumentarTemperatura(); ar.exibirEstado();
        ar.desligar(); ar.exibirEstado();
    }
}

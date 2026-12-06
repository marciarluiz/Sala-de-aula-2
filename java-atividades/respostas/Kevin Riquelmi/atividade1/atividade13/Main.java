public class Main {
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado("LG", 22);

        ar.ligar();
        ar.aumentarTemperatura();
        ar.aumentarTemperatura();
        ar.diminuirTemperatura();
        ar.desligar();
    }
}

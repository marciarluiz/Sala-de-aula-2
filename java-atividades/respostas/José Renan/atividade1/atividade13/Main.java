public class Main {
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado("Samsung", 24);
        ar.ligar();
        ar.diminuirTemperatura();
        ar.diminuirTemperatura();
        ar.aumentarTemperatura();
        ar.desligar();
    }
}

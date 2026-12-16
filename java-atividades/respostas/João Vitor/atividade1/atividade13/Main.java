public class Main {
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado("Philco", 19);

        ar.ligar();
        ar.diminuirTemperatura();
        ar.diminuirTemperatura();
        ar.diminuirTemperatura();
        ar.diminuirTemperatura(); // tenta passar do mínimo de 16°C
        ar.aumentarTemperatura();
        ar.desligar();
    }
}

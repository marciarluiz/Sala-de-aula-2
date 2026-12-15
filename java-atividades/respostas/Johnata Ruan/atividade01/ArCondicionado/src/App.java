public class App {
    public static void main(String[] args) throws Exception {
        ArCondicionado ar = new ArCondicionado();
        ar.marca = "Eletrolux";
        ar.temperatura = 18;
        ar.ligado = false;
        ar.ligar();
        ar.desligar();
        ar.diminuirTemperatura();
        ar.diminuirTemperatura();
        ar.diminuirTemperatura();
        ar.diminuirTemperatura();
        ar.aumentarTemperatura();
        ar.aumentarTemperatura();
    }
}

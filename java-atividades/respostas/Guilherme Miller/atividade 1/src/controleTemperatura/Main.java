package controleTemperatura;

public class Main {
    public static void main(String args[]) {
        arCondicionado ac1 = new arCondicionado("philco", 16, true);
        ac1.aumentarTemperatura();
        ac1.diminuirTemperatura();
        ac1.aumentarTemperatura();
        ac1.mostrarArCondicionado();
    }
}

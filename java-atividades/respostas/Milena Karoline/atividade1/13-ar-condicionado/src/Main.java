public class Main {
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado("LG", 22);
        ControleRemoto controle = new ControleRemoto("AC-01", ar);
        Ambiente quarto = new Ambiente("Quarto", ar);

        System.out.println("=== Ar-Condicionado ===");
        quarto.mostrarAmbiente();

        System.out.println("--- Ligando ---");
        controle.ligar();

        System.out.println("--- Aumentando a temperatura ---");
        controle.aumentarTemperatura();
        controle.aumentarTemperatura();

        System.out.println("--- Diminuindo a temperatura ---");
        controle.diminuirTemperatura();

        System.out.println("--- Desligando ---");
        controle.desligar();

        System.out.println("--- Estado final ---");
        quarto.mostrarAmbiente();
    }
}

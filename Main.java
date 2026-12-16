package atividade13;

public class Main {
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado();
        ar.marca = "Midea";
        ar.temperatura = 28;
        ar.ligado = false;

        ar.exibirEstado();

        ar.aumentarTemperatura(); // desligado
        ar.ligar();
        ar.ligar();               // já ligado

        System.out.println("\n=== Aumentando até o limite ===");
        for (int i = 0; i < 4; i++) {
            ar.aumentarTemperatura();
        }

        System.out.println("\n=== Diminuindo até o limite ===");
        for (int i = 0; i < 16; i++) {
            ar.diminuirTemperatura();
        }

        System.out.println();
        ar.exibirEstado();
        ar.desligar();
        ar.exibirEstado();
    }
}

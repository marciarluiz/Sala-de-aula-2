package atividade13;

public class Main {
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado("Samsung", 29);
        ar.exibirInformacoes();

        ar.aumentarTemperatura(); // aparelho desligado: avisa
        ar.ligar();

        ar.aumentarTemperatura();
        ar.aumentarTemperatura(); // passou de 30: avisa

        for (int i = 0; i < 15; i++) {
            ar.diminuirTemperatura();
        }
        ar.diminuirTemperatura(); // passou de 16: avisa

        ar.exibirInformacoes();
        ar.desligar();
        ar.exibirInformacoes();
    }
}

package atividade11;

public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("LG", 98, 5);
        tv.exibirInformacoes();

        // Tenta passar do limite máximo
        tv.aumentarVolume();
        tv.aumentarVolume();
        tv.aumentarVolume(); // deve avisar que está no máximo

        tv.mudarCanal(12);
        tv.exibirInformacoes();

        // Diminui o volume
        for (int i = 0; i < 5; i++) {
            tv.diminuirVolume();
        }
        tv.exibirInformacoes();
    }
}

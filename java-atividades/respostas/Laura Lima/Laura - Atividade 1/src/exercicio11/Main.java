package exercicio11;

public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao();
        tv.marca = "LG";
        tv.volume = 99;
        tv.canal = 5;

        tv.exibirInformacoes();
        tv.aumentarVolume(); // Vai para 100
        tv.aumentarVolume(); // Testa a trava do limite máximo (100)
        tv.diminuirVolume(); // Vai para 99
        tv.mudarCanal(12);
        tv.exibirInformacoes();
    }
}
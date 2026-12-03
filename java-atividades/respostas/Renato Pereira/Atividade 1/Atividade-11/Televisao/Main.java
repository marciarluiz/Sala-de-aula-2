package Televisao;
public class Main {
    public static void main(String[] args) {

        // Criando um objeto da classe Televisao
        Televisao tv = new Televisao("Samsung", 50, 10);

        // Mostrando informações iniciais
        System.out.println("INFORMAÇÕES INICIAIS:");
        tv.mostrarInformacoes();

        // Aumentando o volume
        tv.aumentarVolume();
        tv.aumentarVolume();
        tv.aumentarVolume();

        // Diminuindo o volume
        tv.diminuirVolume();

        // Mudando de canal
        tv.mudarCanal(25);

        // Mostrando informações atualizadas
        System.out.println("INFORMAÇÕES ATUALIZADAS:");
        tv.mostrarInformacoes();

        // Testando o limite máximo
        for (int i = 0; i < 100; i++) {
            tv.aumentarVolume();
        }

        // Testando o limite mínimo
        for (int i = 0; i < 110; i++) {
            tv.diminuirVolume();
        }

        System.out.println("INFORMAÇÕES FINAIS:");
        tv.mostrarInformacoes();
    }
}

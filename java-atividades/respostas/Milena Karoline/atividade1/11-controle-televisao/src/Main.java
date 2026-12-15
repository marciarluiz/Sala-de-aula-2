public class Main {
    public static void main(String[] args) {
        Televisao televisao = new Televisao("Samsung", 20, 5);
        ControleRemoto controle = new ControleRemoto("RC-01", televisao);
        Canal canalFilmes = new Canal(12, "Filmes");

        System.out.println("=== Controle de Televisao ===");
        televisao.mostrarEstado();

        System.out.println("--- Aumentando o volume ---");
        controle.aumentarVolume();
        controle.aumentarVolume();

        System.out.println("--- Diminuindo o volume ---");
        controle.diminuirVolume();

        System.out.println("--- Mudando de canal ---");
        controle.mudarCanal(7);
        controle.mudarCanal(canalFilmes);

        System.out.println("--- Estado final ---");
        televisao.mostrarEstado();
    }
}

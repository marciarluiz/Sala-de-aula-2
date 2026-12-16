public class Main {
    public static void main(String[] args) {
        Onibus o1 = new Onibus("Marcopolo Torino", 45, 4.50);
        Onibus o2 = new Onibus("Caio Apache", 40, 5.00);
        Bicicleta b1 = new Bicicleta("Caloi Explorer", 1, "MTB");
        Bicicleta b2 = new Bicicleta("Sense Move", 1, "Urbana");

        o1.exibirInformacoes();
        o1.mover();
        o2.exibirInformacoes();
        o2.mover();

        b1.exibirInformacoes();
        b1.mover();
        b2.exibirInformacoes();
        b2.mover();
    }
}
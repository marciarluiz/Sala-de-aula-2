public class Main {
    public static void main(String[] args) {
        Onibus o1 = new Onibus("Mercedes O500", 45, 4.50);
        Onibus o2 = new Onibus("Volvo B270", 50, 5.00);
        Bicicleta b1 = new Bicicleta("Caloi", 1, "Urbana");
        Bicicleta b2 = new Bicicleta("Sense", 1, "Mountain bike");

        o1.exibirInformacoes();
        o1.mover();
        System.out.println();
        o2.exibirInformacoes();
        o2.mover();
        System.out.println();
        b1.exibirInformacoes();
        b1.mover();
        System.out.println();
        b2.exibirInformacoes();
        b2.mover();
    }
}

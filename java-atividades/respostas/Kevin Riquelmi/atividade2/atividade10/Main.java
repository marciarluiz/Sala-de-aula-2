public class Main {
    public static void main(String[] args) {
        Onibus o1 = new Onibus("Mercedes-Benz O500", 45, 4.50);
        Onibus o2 = new Onibus("Volkswagen 17.230", 40, 4.00);
        Bicicleta b1 = new Bicicleta("Caloi Elite", 1, "Montanha");
        Bicicleta b2 = new Bicicleta("Houston", 1, "Urbana");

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

package exercicio10;

public class Main {
    public static void main(String[] args) {
        Onibus o1 = new Onibus("Mercedes-Benz Urbano", 45, 4.90);
        Onibus o2 = new Onibus("Volvo Rodoviário", 50, 35.00);

        Bicicleta b1 = new Bicicleta("Caloi Vulcan", 1, "Mountain Bike");
        Bicicleta b2 = new Bicicleta("Sense Move", 1, "Urbana");

        o1.exibirInformacoes();
        o1.mover();
        System.out.println("---");
        o2.exibirInformacoes();
        o2.mover();
        System.out.println("---");
        b1.exibirInformacoes();
        b1.mover();
        System.out.println("---");
        b2.exibirInformacoes();
        b2.mover();
    }
}
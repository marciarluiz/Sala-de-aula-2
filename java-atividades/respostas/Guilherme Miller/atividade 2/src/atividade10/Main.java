package atividade10;

public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Scania K450", 50, 6.00);
        Onibus onibus2 = new Onibus("Mercedes-Benz OF1721", 55, 5.50);
        Bicicleta bike1 = new Bicicleta("Trek Marlin 5", 1, "Mountain bike");
        Bicicleta bike2 = new Bicicleta("Caloi Vulcan", 1, "Urbana");

        onibus1.exibirInformacoes();
        onibus1.mover();
        System.out.println();
        onibus2.exibirInformacoes();
        onibus2.mover();
        System.out.println();
        bike1.exibirInformacoes();
        bike1.mover();
        System.out.println();
        bike2.exibirInformacoes();
        bike2.mover();
    }
}

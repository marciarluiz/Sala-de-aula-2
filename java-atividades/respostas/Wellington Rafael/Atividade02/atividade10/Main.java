package atividade10;

public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Marcopolo Viale", 45, 4.50);
        Onibus onibus2 = new Onibus("Mercedes O500", 60, 5.00);
        Bicicleta bike1 = new Bicicleta("Caloi 10", 1, "Urbana");
        Bicicleta bike2 = new Bicicleta("Trek Marlin", 1, "Mountain bike");

        onibus1.exibirInformacoes();
        onibus1.mover();
        System.out.println("--------------------");
        onibus2.exibirInformacoes();
        onibus2.mover();
        System.out.println("--------------------");
        bike1.exibirInformacoes();
        bike1.mover();
        System.out.println("--------------------");
        bike2.exibirInformacoes();
        bike2.mover();
    }
}

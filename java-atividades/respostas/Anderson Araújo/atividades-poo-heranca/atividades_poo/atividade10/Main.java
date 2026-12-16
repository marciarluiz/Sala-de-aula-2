public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Marcopolo Torino", 40, 5.50);
        Onibus onibus2 = new Onibus("Mercedes O500", 50, 6.00);
        Bicicleta bicicleta1 = new Bicicleta("Caloi 10", 1, "Urbana");
        Bicicleta bicicleta2 = new Bicicleta("Trek Marlin", 1, "Mountain bike");

        onibus1.exibirInformacoes();
        onibus1.mover();
        System.out.println();
        onibus2.exibirInformacoes();
        onibus2.mover();
        System.out.println();
        bicicleta1.exibirInformacoes();
        bicicleta1.mover();
        System.out.println();
        bicicleta2.exibirInformacoes();
        bicicleta2.mover();
    }
}

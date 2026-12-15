public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Marcopolo Torino", 40, 4.50);
        Onibus onibus2 = new Onibus("Mercedes O500", 50, 5.00);
        Bicicleta bicicleta1 = new Bicicleta("Caloi Explorer", 1, "Mountain bike");
        Bicicleta bicicleta2 = new Bicicleta("Monark Urbana", 1, "Urbana");

        onibus1.exibirInformacoes();
        System.out.println();
        onibus2.exibirInformacoes();
        System.out.println();
        bicicleta1.exibirInformacoes();
        System.out.println();
        bicicleta2.exibirInformacoes();
    }
}

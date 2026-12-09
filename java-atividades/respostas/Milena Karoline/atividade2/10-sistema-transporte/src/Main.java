public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Mercedes-Benz OF-1721", 45, 4.5);
        Onibus onibus2 = new Onibus("Volvo B8R", 50, 5.0);
        Bicicleta bicicleta1 = new Bicicleta("Caloi 10", 1, "Urbana");
        Bicicleta bicicleta2 = new Bicicleta("Trek Marlin", 1, "Esportiva");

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

public class Main {
    public static void main(String[] args) {
        // Criando objetos individualmente
        Onibus onibus1 = new Onibus("Mercedes-Benz", 40, 5.00);
        Onibus onibus2 = new Onibus("Volvo", 55, 5.50);

        Bicicleta bicicleta1 = new Bicicleta("Caloi", 1, "Mountain Bike");
        Bicicleta bicicleta2 = new Bicicleta("Soul Cycles", 1, "Urbana");

        System.out.println("=== ÔNIBUS 1 ===");
        onibus1.exibirInformacoes();

        System.out.println("\n=== ÔNIBUS 2 ===");
        onibus2.exibirInformacoes();

        System.out.println("\n=== BICICLETA 1 ===");
        bicicleta1.exibirInformacoes();

        System.out.println("\n=== BICICLETA 2 ===");
        bicicleta2.exibirInformacoes();
    }
}

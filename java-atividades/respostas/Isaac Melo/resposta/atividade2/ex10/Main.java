package ex10;

public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Mercedes O500", 40, 4.50);
        Onibus onibus2 = new Onibus("Volvo B270F", 50, 5.00);
        Bicicleta bicicleta1 = new Bicicleta("Caloi 10", 1, "urbana");
        Bicicleta bicicleta2 = new Bicicleta("Oggi Big Wheel", 1, "mountain bike");

        onibus1.exibirInformacoes();
        onibus1.mover();

        onibus2.exibirInformacoes();
        onibus2.mover();

        bicicleta1.exibirInformacoes();
        bicicleta1.mover();

        bicicleta2.exibirInformacoes();
        bicicleta2.mover();
    }
}
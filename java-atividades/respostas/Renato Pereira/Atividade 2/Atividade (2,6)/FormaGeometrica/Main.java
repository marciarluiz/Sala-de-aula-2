package FormaGeometrica;

public class Main {

    public static void main(String[] args) {

        Circulo circulo = new Circulo(5);

        Retangulo retangulo = new Retangulo(4, 6);

        System.out.println("=== RESULTADOS ===");

        System.out.println("\nCírculo:");
        circulo.exibirResultado();

        System.out.println("\nRetângulo:");
        retangulo.exibirResultado();
    }
}

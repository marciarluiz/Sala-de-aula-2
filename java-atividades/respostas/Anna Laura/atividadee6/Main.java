package atividadee6;

public class Main {
    public static void main(String[] args) {

        // Criando um objeto Círculo
        Circulo circulo = new Circulo(5);

        // Criando um objeto Retângulo
        Retangulo retangulo = new Retangulo(10, 6);

        // Exibindo os resultados
        System.out.println("===== CÍRCULO =====");
        System.out.println("Raio: " + circulo.getRaio());
        circulo.exibirResultado();

        System.out.println();

        System.out.println("===== RETÂNGULO =====");
        System.out.println("Base: " + retangulo.getBase());
        System.out.println("Altura: " + retangulo.getAltura());
        retangulo.exibirResultado();
    }
}
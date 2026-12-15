package Atividade_06;

public class Main {
    public static void main(String[] args) {

        // Criando os objetos
        Circulo circulo = new Circulo(5);

        Retangulo retangulo = new Retangulo(8, 4);

        // Exibindo a área do círculo
        System.out.println("CÍRCULO");
        circulo.exibirResultado();

        System.out.println("--------------------");

        // Exibindo a área do retângulo
        System.out.println("RETÂNGULO");
        retangulo.exibirResultado();
    }
}

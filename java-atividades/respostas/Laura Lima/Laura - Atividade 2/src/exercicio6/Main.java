package exercicio6;

public class Main {
    public static void main(String[] args) {
        Circulo c = new Circulo(5.0);
        Retangulo r = new Retangulo(4.0, 6.0);

        System.out.print("Círculo -> ");
        c.exibirResultado();

        System.out.print("Retângulo -> ");
        r.exibirResultado();
    }
}
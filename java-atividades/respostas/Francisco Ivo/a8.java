
class Lampada {
    String cor;
    int potencia;
    boolean ligada;

    void ligar() {
        ligada = true;
        System.out.println("Lampada ligada!");
    }

    void desligar() {
        ligada = false;
        System.out.println("Lampada desligada!");
    }

    void mostrarEstado() {
        System.out.println("Cor: " + cor);
        System.out.println("Potencia: " + potencia + "W");

        if (ligada) {
            System.out.println("Estado: Ligada");
        } else {
            System.out.println("Estado: Desligada");
        }

        System.out.println("----------------");
    }
}

public class Atividade8 {
    public static void main(String[] args) {
        Lampada lampada1 = new Lampada();
        lampada1.cor = "Branca";
        lampada1.potencia = 12;
        lampada1.ligar();

        Lampada lampada2 = new Lampada();
        lampada2.cor = "Amarela";
        lampada2.potencia = 9;
        lampada2.desligar();

        lampada1.mostrarEstado();
        lampada2.mostrarEstado();
    }
}

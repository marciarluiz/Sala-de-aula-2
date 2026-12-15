class Lampada {
    // Atributos
    String cor;
    int potencia; // em watts
    boolean ligada;

    // Construtor
    Lampada(String cor, int potencia) {
        this.cor = cor;
        this.potencia = potencia;
        this.ligada = false; // toda lâmpada começa desligada
    }

    // Métodos
    void ligar() {
        ligada = true;
    }

    void desligar() {
        ligada = false;
    }

    void mostrarEstado() {
        System.out.println("Cor: " + cor);
        System.out.println("Potência: " + potencia + "W");
        System.out.println("Estado: " + (ligada ? "Ligada" : "Desligada"));
        System.out.println("-----------------------------");
    }
}

public class Atividade8 {
    public static void main(String[] args) {
        // 1 e 2. Dois objetos com informações diferentes
        Lampada lampada1 = new Lampada("Branca", 60);
        Lampada lampada2 = new Lampada("Amarela", 15);

        // 3. Uma ligada e a outra desligada
        lampada1.ligar();
        lampada2.desligar();

        // 4. Demonstração do funcionamento
        System.out.println("Lâmpada 1:");
        lampada1.mostrarEstado();

        System.out.println("Lâmpada 2:");
        lampada2.mostrarEstado();
    }
}
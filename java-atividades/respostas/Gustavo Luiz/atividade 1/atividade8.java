public class Lampada {
    // Atributos da classe
    String cor;
    int potencia; // em Watts (W)
    boolean ligada;

    // Método para ligar a lâmpada
    public void ligar() {
        ligada = true;
        System.out.println("A lâmpada " + cor + " foi ligada. 💡");
    }

    // Método para desligar a lâmpada
    public void desligar() {
        ligada = false;
        System.out.println("A lâmpada " + cor + " foi desligada. 🌑");
    }

    // Método para mostrar o estado atual da lâmpada
    public void mostrarEstado() {
        String status = ligada ? "Ligada" : "Desligada";
        System.out.println("----------------------------------------");
        System.out.println("Cor da Lâmpada: " + cor);
        System.out.println("Potência: " + potencia + "W");
        System.out.println("Estado Atual: " + status);
        System.out.println("----------------------------------------");
    }

    // Método principal (main) para executar o programa
    public static void main(String[] args) {
        // 1 e 2. Criando dois objetos da classe Lampada e atribuindo informações diferentes
        Lampada lampada1 = new Lampada();
        lampada1.cor = "Branca Fria";
        lampada1.potencia = 12;

        Lampada lampada2 = new Lampada();
        lampada2.cor = "RGB Colorida";
        lampada2.potencia = 9;

        // 3. Configurando uma lâmpada para estar ligada e a outra desligada
        lampada1.ligada = true;   // Lâmpada 1 começa ligada
        lampada2.ligada = false;  // Lâmpada 2 começa desligada

        // 4. Utilizando o método mostrarEstado() para demonstrar o funcionamento
        System.out.println("=== ESTADO INICIAL DAS LÂMPADAS ===");
        lampada1.mostrarEstado();
        lampada2.mostrarEstado();

        // Testando a alternância dos estados
        System.out.println("\n=== ALTERANDO OS ESTADOS ===");
        lampada1.desligar(); // Desligando a primeira
        lampada2.ligar();    // Ligando a segunda

        // Exibindo o estado final
        System.out.println("\n=== ESTADO FINAL DAS LÂMPADAS ===");
        lampada1.mostrarEstado();
        lampada2.mostrarEstado();
    }
}
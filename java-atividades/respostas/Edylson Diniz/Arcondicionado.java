public class ArCondicionado {

    // Atributos
    private String marca;
    private int temperatura; // de 16 a 30 °C
    private boolean ligado;

    // Getters e Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(int temperatura) {
        if (temperatura >= 16 && temperatura <= 30) {
            this.temperatura = temperatura;
        } else {
            System.out.println("Temperatura inválida. Use valores de 16 a 30 °C.");
        }
    }

    public boolean isLigado() {
        return ligado;
    }

    // Métodos
    public void ligar() {
        if (ligado) {
            System.out.println("O ar-condicionado " + marca + " já está ligado.");
        } else {
            ligado = true;
            System.out.println("O ar-condicionado " + marca + " foi ligado.");
        }
    }

    public void desligar() {
        if (!ligado) {
            System.out.println("O ar-condicionado " + marca + " já está desligado.");
        } else {
            ligado = false;
            System.out.println("O ar-condicionado " + marca + " foi desligado.");
        }
    }

    public void aumentarTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho para alterar a temperatura.");
        } else if (temperatura >= 30) {
            System.out.println("Temperatura no máximo: " + temperatura + " °C");
        } else {
            temperatura++;
            System.out.println("Temperatura aumentada para " + temperatura + " °C");
        }
    }

    public void diminuirTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho para alterar a temperatura.");
        } else if (temperatura <= 16) {
            System.out.println("Temperatura no mínimo: " + temperatura + " °C");
        } else {
            temperatura--;
            System.out.println("Temperatura diminuída para " + temperatura + " °C");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Temperatura: " + temperatura + " °C");
        System.out.println("Situação: " + (ligado ? "Ligado" : "Desligado"));
    }

    // Método main
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado();
        ar.setMarca("LG");
        ar.setTemperatura(24);

        System.out.println("=== Estado inicial ===\n");
        ar.exibirInformacoes();

        System.out.println("\n=== Ligando e desligando ===\n");
        ar.aumentarTemperatura(); // teste: aparelho desligado
        ar.ligar();
        ar.ligar(); // teste: já está ligado
        ar.desligar();
        ar.desligar(); // teste: já está desligado
        ar.ligar();

        System.out.println("\n=== Alterando a temperatura ===\n");
        ar.aumentarTemperatura();
        ar.aumentarTemperatura();
        ar.diminuirTemperatura();
        ar.exibirInformacoes();

        System.out.println("\n=== Teste dos limites ===\n");
        ar.setTemperatura(29);
        ar.aumentarTemperatura();
        ar.aumentarTemperatura(); // já está no máximo

        ar.setTemperatura(17);
        ar.diminuirTemperatura();
        ar.diminuirTemperatura(); // já está no mínimo

        System.out.println("\n=== Informações atualizadas ===\n");
        ar.exibirInformacoes();
    }
}

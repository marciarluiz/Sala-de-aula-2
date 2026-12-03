package ArCondicionado;
public class ArCondicionado {
    String marca;
    int temperatura;
    boolean ligado;

    // Construtor
    public ArCondicionado(String marca, int temperatura, boolean ligado) {
        this.marca = marca;

        if (temperatura >= 16 && temperatura <= 30) {
            this.temperatura = temperatura;
        } else {
            this.temperatura = 16;
        }

        this.ligado = ligado;
    }

    // Método para ligar
    public void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado ligado!");
    }

    // Método para desligar
    public void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado desligado!");
    }

    // Método para aumentar a temperatura
    public void aumentarTemperatura() {
        if (temperatura < 30) {
            temperatura++;
            System.out.println("Temperatura aumentada!");
        } else {
            System.out.println("Temperatura máxima atingida!");
        }
    }

    // Método para diminuir a temperatura
    public void diminuirTemperatura() {
        if (temperatura > 16) {
            temperatura--;
            System.out.println("Temperatura diminuída!");
        } else {
            System.out.println("Temperatura mínima atingida!");
        }
    }

    // Método para mostrar informações
    public void mostrarInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Temperatura: " + temperatura + " °C");

        if (ligado) {
            System.out.println("Estado: Ligado");
        } else {
            System.out.println("Estado: Desligado");
        }

        System.out.println("----------------------");
    }
}

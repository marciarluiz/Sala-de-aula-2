package exercicio5;
public class Celular {
    String marca;
    String modelo;
    int bateria;

    public void ligar() {
        if (bateria > 0) {
            System.out.println("O celular " + marca + " " + modelo + " está ligando...");
        } else {
            System.out.println("Sem bateria! Conecte o carregador.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo + " | Bateria: " + bateria + "%");
    }

    public void carregarBateria(int carga) {
        bateria += carga;
        if (bateria > 100) {
            bateria = 100;
        }
        System.out.println("Carregando " + modelo + "... Bateria atual: " + bateria + "%");
    }
}
// Atividade 5 - celular com nível de bateria
public class Celular {
    String marca;
    String modelo;
    int bateria;

    Celular(String marca, String modelo, int bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
    }

    void ligar() {
        System.out.println("Inicializando o " + modelo + "... aparelho pronto para uso.");
    }

    void carregarBateria() {
        bateria = 100;
        System.out.println(modelo + " terminou de carregar: bateria cheia (100%).");
    }

    void exibirInformacoes() {
        System.out.println("Aparelho: " + marca + " " + modelo);
        System.out.println("Carga atual da bateria: " + bateria + "%");
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
    }
}

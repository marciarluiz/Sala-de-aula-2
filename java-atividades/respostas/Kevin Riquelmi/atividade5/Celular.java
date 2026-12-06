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
        System.out.println(modelo + " ligado!");
    }

    void carregarBateria() {
        bateria = 100;
        System.out.println(modelo + " carregado! Bateria: " + bateria + "%");
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
        System.out.println("--------------------");
    }
}

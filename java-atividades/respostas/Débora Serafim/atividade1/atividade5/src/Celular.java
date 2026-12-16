public class Celular {
    String marca;
    String modelo;
    int bateria;

    void ligar() {
        System.out.println(modelo + " está ligado.");
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
        System.out.println("--------------------");
    }

    void carregarBateria() {
        bateria = 100;
        System.out.println(modelo + " carregado.");
    }

    public static void main(String[] args) {
        Celular celular1 = new Celular();
        celular1.marca = "Samsung";
        celular1.modelo = "Galaxy A15";
        celular1.bateria = 30;

        Celular celular2 = new Celular();
        celular2.marca = "Motorola";
        celular2.modelo = "Moto G84";
        celular2.bateria = 50;

        celular1.exibirInformacoes();
        celular1.ligar();
        celular1.carregarBateria();
        celular1.exibirInformacoes();

        celular2.exibirInformacoes();
        celular2.ligar();
        celular2.carregarBateria();
        celular2.exibirInformacoes();
    }
}
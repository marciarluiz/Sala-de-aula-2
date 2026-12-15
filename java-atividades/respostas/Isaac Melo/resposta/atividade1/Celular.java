public class Celular {
    String marca;
    String modelo;
    int bateria;

    void ligar() {
        System.out.println(marca + " " + modelo + " ligado!");
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca + ", modelo: " + modelo + ", bateria: " + bateria + "%");
    }

    void carregarBateria() {
        bateria = 100;
        System.out.println(modelo + " carregado!");
    }

    public static void main(String[] args) {
        Celular celular1 = new Celular();
        celular1.marca = "Samsung";
        celular1.modelo = "Galaxy A15";
        celular1.bateria = 20;

        Celular celular2 = new Celular();
        celular2.marca = "Motorola";
        celular2.modelo = "Moto G54";
        celular2.bateria = 45;

        celular1.ligar();
        celular2.ligar();

        celular1.exibirInformacoes();
        celular2.exibirInformacoes();

        celular1.carregarBateria();
        celular2.carregarBateria();

        celular1.exibirInformacoes();
        celular2.exibirInformacoes();
    }
}
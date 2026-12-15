package atividade1.exercicio5;

public class celular {String marca;
    String modelo;
    int bateria;

    void ligar() {
        System.out.println("Celular ligado!");
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
    }

    void carregarBateria() {
        bateria = 100;
        System.out.println("Bateria carregada!");
    }
}
    


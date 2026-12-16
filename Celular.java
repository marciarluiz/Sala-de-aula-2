package atividade05;

public class Celular {
    String marca;
    String modelo;
    int bateria; // porcentagem
    boolean ligado;

    void ligar() {
        ligado = true;
        System.out.println(marca + " " + modelo + " ligado.");
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
        System.out.println("--------------------");
    }

    void carregarBateria() {
        System.out.println("Carregando " + marca + " " + modelo + "...");
        while (bateria < 100) {
            bateria += 10;
            if (bateria > 100) {
                bateria = 100;
            }
            System.out.println("  Bateria em " + bateria + "%");
        }
        System.out.println("Carregamento concluído.");
    }
}

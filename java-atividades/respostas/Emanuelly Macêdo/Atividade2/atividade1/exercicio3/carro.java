package atividade1.exercicio3;

public class carro { String modelo;
    String marca;
    int ano;
    boolean ligado;

    void ligar() {
        if (!ligado) {
            ligado = true;
            System.out.println(modelo + " foi ligado!");
        } else {
            System.out.println(modelo + " já está ligado!");
        }
    }

    void desligar() {
        ligado = false;
        System.out.println(modelo + " foi desligado!");
    }

    void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Marca: " + marca);
        System.out.println("Ano: " + ano);
        System.out.println("Ligado: " + ligado);
    }
}


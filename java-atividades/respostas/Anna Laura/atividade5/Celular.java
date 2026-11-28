package atividade5;
public class Celular {
    String marca;
    String modelo;
    int bateria;

    public void ligar() {
        System.out.println("O celular foi ligado");
    }

    public void exibirInformacoes() {
        System.out.println("Marca:" + marca);
        System.out.println("Modelo:" + modelo);
        System.out.println("Bateria:" + bateria);
    }

    public static void main(String[] args) {
        Celular celular1 = new Celular();
        celular1.marca = "Samsung";
        celular1.modelo = "Galaxy S21";
        celular1.bateria = 4000;
        celular1.ligar();
        celular1.exibirInformacoes();

        Celular celular2 = new Celular();
        celular2.marca = "Apple";
        celular2.modelo = "iPhone 13";
        celular2.bateria = 3095;
        celular2.ligar();
        celular2.exibirInformacoes();
    }
}
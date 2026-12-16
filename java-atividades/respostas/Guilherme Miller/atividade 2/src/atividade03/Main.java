package atividade03;

public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Chevrolet", "Onix", 2023, 5);
        Moto moto = new Moto("Yamaha", "Fazer 250", 2022, 1);

        carro.exibirInformacoes();
        carro.ligar();

        System.out.println();

        moto.exibirInformacoes();
        moto.ligar();
    }
}
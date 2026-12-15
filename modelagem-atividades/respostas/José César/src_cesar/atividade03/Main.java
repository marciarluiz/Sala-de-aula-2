package atividade03;

public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro("Civic", "Honda", 2020);
        Carro carro2 = new Carro("Onix", "Chevrolet", 2022);

        carro1.exibirInformacoes();
        carro1.ligar();
        carro1.ligar(); // desafio: não liga duas vezes seguidas
        carro1.exibirInformacoes();
        carro1.desligar();

        System.out.println();

        carro2.exibirInformacoes();
        carro2.ligar();
        carro2.exibirInformacoes();
        carro2.desligar();
        carro2.desligar();
        carro2.exibirInformacoes();
    }
}

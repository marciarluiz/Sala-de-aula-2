package atividade03;

public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Chevrolet", "Onix", 2022, 4);
        Moto moto = new Moto("Honda", "CG 160", 2021, 160);

        carro.exibirInformacoes();
        carro.ligar();
        System.out.println("--------------------");
        moto.exibirInformacoes();
        moto.ligar();
    }
}

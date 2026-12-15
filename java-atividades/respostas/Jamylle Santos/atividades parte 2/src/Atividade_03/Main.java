package Atividade_03;

public class Main {
    public static void main(String[] args) {

        // Criando os objetos
        Carro carro = new Carro("Toyota", "Corolla", 2023, 4);

        Moto moto = new Moto("Yamaha", "Fazer", 2023, 250);

        // Exibindo informações do carro
        System.out.println("CARRO");
        carro.exibirInformacoes();
        carro.ligar();

        System.out.println("--------------------");

        // Exibindo informações da moto
        System.out.println("MOTO");
        moto.exibirInformacoes();
        moto.ligar();
    }
}

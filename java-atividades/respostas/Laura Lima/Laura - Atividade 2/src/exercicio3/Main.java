package exercicio3;

public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Fiat", "Argo", 2024, 4);
        Moto moto = new Moto("Yamaha", "MT-03", 2023, 321);

        carro.exibirInformacoes();
        carro.ligar();

        System.out.println("---");

        moto.exibirInformacoes();
        moto.ligar();
    }
}
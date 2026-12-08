package ex03;

public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Fiat", "Argo", 2022, 4);
        Moto moto = new Moto("Honda", "CG 160", 2021, 160);

        carro.exibirInformacoes();
        carro.ligar();

        moto.exibirInformacoes();
        moto.ligar();
    }
}
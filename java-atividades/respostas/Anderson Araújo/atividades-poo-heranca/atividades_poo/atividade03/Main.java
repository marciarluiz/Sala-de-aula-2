public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Chevrolet", "Onix", 2022, 4);
        Moto moto = new Moto("Honda", "CB 500", 2021, 500);

        carro.exibirInformacoes();
        carro.ligar();
        System.out.println();
        moto.exibirInformacoes();
        moto.ligar();
    }
}

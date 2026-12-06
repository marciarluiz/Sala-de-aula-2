public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro("Onix", "Chevrolet", 2022);
        Carro carro2 = new Carro("Gol", "Volkswagen", 2020);

        carro1.exibirInformacoes();
        carro2.exibirInformacoes();

        carro1.ligar();
        carro1.ligar();
        carro1.desligar();
        carro1.ligar();

        carro2.ligar();
        carro2.desligar();

        carro1.exibirInformacoes();
        carro2.exibirInformacoes();
    }
}

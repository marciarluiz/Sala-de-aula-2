public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro("Uno", "Fiat", 2015);
        Carro carro2 = new Carro("Gol", "Volkswagen", 2020);
        Motor motor1 = new Motor("Flex", 75, carro1);
        Motorista motorista1 = new Motorista("Joao Silva", "123456789", carro1);

        carro1.exibirInformacoes();
        carro1.ligar();
        carro1.ligar();
        carro1.desligar();
        carro1.exibirInformacoes();

        carro2.exibirInformacoes();
        carro2.ligar();
        carro2.exibirInformacoes();

        motor1.exibirDados();
        motorista1.exibirDados();
    }
}

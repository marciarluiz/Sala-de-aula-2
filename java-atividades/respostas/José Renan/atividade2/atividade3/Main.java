public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Hyundai", "HB20", 2023, 4);
        Moto moto = new Moto("Yamaha", "Fazer", 2024, 250);
        carro.exibirInformacoes(); carro.ligar();
        moto.exibirInformacoes(); moto.ligar();
    }
}

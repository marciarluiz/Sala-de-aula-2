public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Toyota", "Corolla", 2022, 4);
        Moto moto = new Moto("Honda", "CB 500", 2021, 500);

        System.out.println("=== Carro ===");
        carro.exibirInformacoes();
        carro.ligar();

        System.out.println("\n=== Moto ===");
        moto.exibirInformacoes();
        moto.ligar();
    }
}

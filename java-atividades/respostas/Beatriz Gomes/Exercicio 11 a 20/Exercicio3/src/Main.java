public class Main {
    public static void main(String[] args) {
       
        Carro carro = new Carro("Toyota", "Corolla", 2022, 4);
        Moto moto = new Moto("Honda", "CB 500", 2023, 500);

        System.out.println("=== Dados do Carro ===");
        carro.exibirInformacoes();

        System.out.println("\n=== Dados da Moto ===");
        moto.exibirInformacoes();
    }
}

package atividadee3;

public class Main {
    public static void main(String[] args) {

        // Criando um objeto Carro
        Carro carro = new Carro("Toyota", "Corolla", 2024, 4);

        // Criando um objeto Moto
        Moto moto = new Moto("Honda", "CG 160", 2023, 1);

        // Exibindo informações do carro
        System.out.println("===== DADOS DO CARRO =====");
        carro.ExibirInformacoes();
        carro.ligar();

        System.out.println();

        // Exibindo informações da moto
        System.out.println("===== DADOS DA MOTO =====");
        moto.ExibirInformacoes();
        moto.ligar();
    }
}
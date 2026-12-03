package Cadastrodeveiculos;
public class MainCadastrodeveiculos {

    public static void main(String[] args) {

        // Criando os objetos
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        // Informações do primeiro carro
        carro1.modelo = "Civic";
        carro1.marca = "Honda";
        carro1.ano = 2022;

        // Informações do segundo carro
        carro2.modelo = "Onix";
        carro2.marca = "Chevrolet";
        carro2.ano = 2023;

        // Exibindo informações do primeiro carro
        System.out.println("=== CARRO 1 ===");
        carro1.exibirInformacoes();

        // Testando os métodos do primeiro carro
        carro1.ligar();
        carro1.ligar();
        carro1.desligar();

        System.out.println("------------------------");

        // Exibindo informações do segundo carro
        System.out.println("=== CARRO 2 ===");
        carro2.exibirInformacoes();

        // Testando os métodos do segundo carro
        carro2.ligar();
        carro2.desligar();
        carro2.desligar();
    }
}


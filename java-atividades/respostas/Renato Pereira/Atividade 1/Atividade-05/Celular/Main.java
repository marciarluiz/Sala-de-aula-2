package Celular;
public class Main {

    public static void main(String[] args) {

        // Criando os objetos
        Celular celular1 = new Celular();
        Celular celular2 = new Celular();

        // Informações do primeiro celular
        celular1.marca = "Samsung";
        celular1.modelo = "Galaxy S24";
        celular1.bateria = 30;

        // Informações do segundo celular
        celular2.marca = "Apple";
        celular2.modelo = "iPhone 15";
        celular2.bateria = 50;

        // Exibindo informações do primeiro celular
        System.out.println("=== CELULAR 1 ===");
        celular1.exibirInformacoes();

        // Ligando e carregando o primeiro celular
        celular1.ligar();
        celular1.carregarBateria();
        celular1.exibirInformacoes();

        System.out.println("------------------------");

        // Exibindo informações do segundo celular
        System.out.println("=== CELULAR 2 ===");
        celular2.exibirInformacoes();

        // Ligando e carregando o segundo celular
        celular2.ligar();
        celular2.carregarBateria();
        celular2.exibirInformacoes();
    }
}

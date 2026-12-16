public class Main {
    public static void main(String[] args) {
        Carro hatch = new Carro("Kwid", "Renault", 2024);
        Carro sedan = new Carro("Corolla", "Toyota", 2019);

        hatch.exibirInformacoes();
        sedan.exibirInformacoes();

        hatch.ligar();
        hatch.ligar(); // segunda tentativa seguida
        sedan.ligar();

        hatch.desligar();
        hatch.exibirInformacoes();
        sedan.exibirInformacoes();
    }
}

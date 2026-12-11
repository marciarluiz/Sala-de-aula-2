public class Main {
    public static void main(String[] args) {
        Carro a = new Carro("Uno", "Fiat", 2015, false);
        Carro b = new Carro("Onix", "Chevrolet", 2022, false);
        a.ligar(); a.ligar(); a.exibirInformacoes(); a.desligar(); a.exibirInformacoes();
        b.ligar(); b.exibirInformacoes(); b.desligar(); b.exibirInformacoes();
    }
}

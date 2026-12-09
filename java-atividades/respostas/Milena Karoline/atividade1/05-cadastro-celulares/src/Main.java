public class Main {
    public static void main(String[] args) {
        Bateria bateria1 = new Bateria(5000, 50);
        Bateria bateria2 = new Bateria(4000, 30);
        Celular celular1 = new Celular("Samsung", "Galaxy S23", bateria1.getNivel());
        Celular celular2 = new Celular("Apple", "iPhone 14", bateria2.getNivel());
        Carregador carregador = new Carregador("Samsung", 25);

        celular1.exibirInformacoes();
        celular1.ligar();
        carregador.carregarCelular(celular1);
        celular1.exibirInformacoes();

        celular2.exibirInformacoes();
        celular2.ligar();
        celular2.carregarBateria(50);
        celular2.exibirInformacoes();
    }
}

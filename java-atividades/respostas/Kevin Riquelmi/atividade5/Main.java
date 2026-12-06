public class Main {
    public static void main(String[] args) {
        Celular c1 = new Celular("Samsung", "Galaxy A54", 45);
        Celular c2 = new Celular("Apple", "iPhone 13", 20);

        c1.ligar();
        c1.exibirInformacoes();
        c1.carregarBateria();

        c2.ligar();
        c2.exibirInformacoes();
        c2.carregarBateria();
    }
}

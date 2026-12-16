package cadastroCelulares;

public class Main {
    public static void main(String[] args) {
        Celular c1 = new Celular("Apple", "Iphone 13", 35);
        Celular c2 = new Celular("Apple", "Iphone 11", 87);
        Celular c3 = new Celular("Apple", "Iphone 15", 17);

        c1.carregarBateria();
        c2.carregarBateria();
        c3.carregarBateria();

        c1.ligar();
        c2.ligar();
        c3.ligar();

        c1.exibirInformacoes();
        c2.exibirInformacoes();
        c3.exibirInformacoes();
    }
}

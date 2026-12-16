package cadastroVeiculo;

public class Main {
    public static void main(String[] args) {
        Carro c1 = new Carro("HB20", "HYUNDAI", 2022, false);
        Carro c2 = new Carro("RENEGADE", "JEEP", 2025, true);
        Carro c3 = new Carro("GOL", "VOLKSWAGEN", 2012, false);

        c3.ligar();
        c2.desligar();
        c1.ligar();

        c1.exibirInformacoes();
        c2.exibirInformacoes();
        c3.exibirInformacoes();
    }
}

public class Main {
    public static void main(String[] args) {
        Carro hb20 = new Carro("HB20", "Hyundai", 2023);
        Carro argo = new Carro("Argo", "Fiat", 2021);
        hb20.exibirInformacoes();
        argo.exibirInformacoes();
        hb20.ligar();
        hb20.ligar();
        hb20.desligar();
        argo.ligar();
        argo.desligar();
        hb20.exibirInformacoes();
        argo.exibirInformacoes();
    }
}

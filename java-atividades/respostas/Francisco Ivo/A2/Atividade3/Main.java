
public class Main {
    public static void main(String[] args) {

        Carro carro = new Carro("Fiat", "Uno", 2020, 4);
        Moto moto = new Moto("Honda", "CG", 2022, 160);

        System.out.println("CARRO");
        carro.ligar();
        carro.exibirInformacoes();

        System.out.println("MOTO");
        moto.ligar();
        moto.exibirInformacoes();
    }
}

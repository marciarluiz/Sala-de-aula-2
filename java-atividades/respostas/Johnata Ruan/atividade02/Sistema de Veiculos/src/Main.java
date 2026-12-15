public class Main {
    public static void main(String[] args) throws Exception {
        Carro carro1 = new Carro("Chevrollet", "Chevette", 1998, 4);
        Moto moto1 = new Moto("Honda", "Bros", 2016, 160);

        carro1.ligar();
        carro1.exibirInformacoes();

        moto1.ligar();
        moto1.exibirInformacoes();
    }
}

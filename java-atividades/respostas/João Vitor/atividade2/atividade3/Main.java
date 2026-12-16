/*
 * Atividade 3 - Teste ligando um carro e uma moto.
 */
public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Toyota", "Corolla", 2019, 4);
        Moto moto = new Moto("Kawasaki", "Ninja 400", 2020, 399);

        carro.exibirInformacoes();
        carro.ligar();

        moto.exibirInformacoes();
        moto.ligar();
    }
}

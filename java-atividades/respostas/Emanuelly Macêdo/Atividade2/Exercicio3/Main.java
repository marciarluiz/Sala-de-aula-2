package Atividade2.Exercicio3;

public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Toyota", "Corolla", 2022, 4);
        Moto moto = new Moto("Honda", "CG", 2023, 160);

        carro.ligar();
        moto.ligar();
    }
}

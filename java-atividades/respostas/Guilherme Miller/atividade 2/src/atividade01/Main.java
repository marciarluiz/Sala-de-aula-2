package atividade01;

public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Pedro Gabriel", 4500.00, 900.00);
        Vendedor vendedor = new Vendedor("João Lucas", 2500.00, 350.00);

        gerente.exibirDados();
        System.out.println();
        vendedor.exibirDados();
    }
}

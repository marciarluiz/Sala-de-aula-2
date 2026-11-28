package atividade01;

public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos Silva", 6000.00, 1500.00);
        Vendedor vendedor = new Vendedor("Mariana Costa", 2500.00, 800.00);

        gerente.exibirDados();
        System.out.println("--------------------");
        vendedor.exibirDados();
    }
}

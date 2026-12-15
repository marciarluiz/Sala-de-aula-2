package atividade05;

public class Main {
    public static void main(String[] args) {
        Celular cel1 = new Celular("Samsung", "Galaxy S23", 40);
        Celular cel2 = new Celular("Apple", "iPhone 14", 75);

        cel1.ligar();
        cel1.exibirInformacoes();
        cel2.exibirInformacoes();

        cel1.carregarBateria();
        System.out.println();
        cel2.carregarBateria();
        System.out.println();

        cel1.exibirInformacoes();
        cel2.exibirInformacoes();
    }
}

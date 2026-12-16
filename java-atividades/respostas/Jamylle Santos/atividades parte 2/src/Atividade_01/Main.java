package Atividade_01;

public class Main {
    public static void main(String[] args) {

        // Criando o gerente
        Gerente gerente = new Gerente("Maria", 4000, 1000);

        // Criando o vendedor
        Vendedor vendedor = new Vendedor("Pedro", 2000, 500);

        // Exibindo os dados
        System.out.println("GERENTE");
        gerente.exibirDados();

        System.out.println("--------------------");

        System.out.println("VENDEDOR");
        vendedor.exibirDados();
    }
}


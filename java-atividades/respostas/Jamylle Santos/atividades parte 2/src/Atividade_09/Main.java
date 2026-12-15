package Atividade_09;

public class Main {
    public static void main(String[] args) {

        // Criando os objetos
        Televisao televisao = new Televisao("Samsung", 10);

        Computador computador = new Computador("Dell", "Windows 11");

        // Testando a televisão
        System.out.println("TELEVISÃO");

        televisao.ligar();
        televisao.exibirEstado();

        televisao.desligar();
        televisao.exibirEstado();

        System.out.println("--------------------");

        // Testando o computador
        System.out.println("COMPUTADOR");

        computador.ligar();
        computador.exibirEstado();

        computador.desligar();
        computador.exibirEstado();
    }
}

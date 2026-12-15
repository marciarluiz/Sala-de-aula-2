package exercicio5;
public class Main {
    public static void main(String[] args) {
        Celular cel1 = new Celular();
        cel1.marca = "Samsung";
        cel1.modelo = "Galaxy S24";
        cel1.bateria = 35;

        Celular cel2 = new Celular();
        cel2.marca = "Apple";
        cel2.modelo = "iPhone 15";
        cel2.bateria = 80;

        cel1.exibirInformacoes();
        cel1.ligar();
        cel1.carregarBateria(40);

        System.out.println("---");

        cel2.exibirInformacoes();
        cel2.ligar();
        cel2.carregarBateria(30); } }
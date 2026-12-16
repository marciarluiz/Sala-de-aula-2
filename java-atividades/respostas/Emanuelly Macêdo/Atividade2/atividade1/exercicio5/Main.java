package atividade1.exercicio5;

public class Main { public static void main(String[] args) {

        celular celular1 = new celular();
        celular celular2 = new celular();

        celular1.marca = "Samsung";
        celular1.modelo = "A54";
        celular1.bateria = 30;

        celular2.marca = "Apple";
        celular2.modelo = "iPhone 15";
        celular2.bateria = 50;

        celular1.ligar();
        celular2.ligar();

        celular1.carregarBateria();
        celular2.carregarBateria();

        celular1.exibirInformacoes();
        celular2.exibirInformacoes();
    }
}
    


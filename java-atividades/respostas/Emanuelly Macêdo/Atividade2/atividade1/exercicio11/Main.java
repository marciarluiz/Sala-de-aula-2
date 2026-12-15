package atividade1.exercicio11;

public class Main {public static void main(String[] args) {

        televisão tv = new televisão();

        tv.marca = "Samsung";
        tv.volume = 50;
        tv.canal = 10;

        tv.aumentarVolume();
        tv.aumentarVolume();

        tv.diminuirVolume();

        tv.mudarCanal(25);

        tv.exibirInformacoes();
    }
}
    


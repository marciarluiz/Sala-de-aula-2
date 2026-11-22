package Atividade11;

public class Main {
    public static void main(String[] args){
        Televisao televisao1 = new Televisao("Toshiba", 9, 2);
        Televisao televisao2 = new Televisao("LG", 2, 3);



        televisao1.aumentarVolume();
        televisao2.diminuirVolume();

        televisao1.mudarCanal(4);
        televisao2.mudarCanal(9);


        System.out.println(televisao1.exibirInformacoes());
        System.out.println(televisao2.exibirInformacoes());
    }

}

public class Televisao{

    public String marca;
    public int volume;
    public int canal;

    public void aumentarVolume(){
        volume += 1;
        System.out.println("Volume : "+ volume);
    }

    public void diminuirVolume(){
        volume -= 1;
        System.out.println("Volume : "+ volume);
    }
    public void mudarCanal(int novoCanal){
        canal = novoCanal;
        System.out.println("Canal :"+canal);
    }
}
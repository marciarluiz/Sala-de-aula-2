public class App {
    public static void main(String[] args) throws Exception {
       Televisao tv = new Televisao();

        tv.marca = "Sansung";
        tv.volume = 18;
        tv.canal = 3;

       tv.aumentarVolume();
       tv.aumentarVolume();
       tv.aumentarVolume();
       tv.diminuirVolume();
       tv.diminuirVolume();
       tv.diminuirVolume();
       tv.mudarCanal(5);
       tv.mudarCanal(15);
    }
}

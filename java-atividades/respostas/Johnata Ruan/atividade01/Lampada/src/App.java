public class App {
    public static void main(String[] args) throws Exception {
       Lampada lampada1 = new Lampada();
       Lampada lampada2 = new Lampada();

       lampada1.cor = "Branco";
       lampada1.potencia = 90;
       lampada1.ligada = true;

       lampada2.cor = "Amarela";
       lampada2.potencia = 90;
       lampada2.ligada = false;

       lampada1.mostrarEstado();
       lampada2.mostrarEstado();

    }
}

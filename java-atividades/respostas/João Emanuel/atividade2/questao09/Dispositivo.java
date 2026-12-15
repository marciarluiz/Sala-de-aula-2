public class Dispositivo {
    private String marca;
    private boolean ligado;

    public Dispositivo(String marca, boolean ligado) {
        this.marca = marca;
        this.ligado = ligado;
    }

    public void ligar() { ligado = true; }

    public void desligar() { ligado = false; }

    public void exibirEstado() { System.out.println("marca: " + marca + " | " + "ligado: " + ligado); }
}

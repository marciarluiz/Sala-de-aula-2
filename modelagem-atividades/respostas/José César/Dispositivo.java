public class Dispositivo {
    private String marca;
    private boolean ligado;

    public Dispositivo(String marca) {
        this.marca = marca;
        this.ligado = false;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public boolean isLigado() { return ligado; }

    public void ligar() {
        ligado = true;
    }

    public void desligar() {
        ligado = false;
        System.out.println(marca + " desligado");
    }

    public void exibirEstado() {
        System.out.println(marca + " está " + (ligado ? "ligado" : "desligado"));
    }
}

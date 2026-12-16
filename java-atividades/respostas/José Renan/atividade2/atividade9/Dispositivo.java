public class Dispositivo {
    private String marca;
    private boolean ligado;
    public Dispositivo(String marca) { this.marca = marca; this.ligado = false; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public boolean isLigado() { return ligado; }
    public void setLigado(boolean ligado) { this.ligado = ligado; }
    public void ligar() { ligado = true; System.out.println("Dispositivo " + marca + " ligado."); }
    public void desligar() { ligado = false; System.out.println("Dispositivo " + marca + " desligado."); }
    public void exibirEstado() { System.out.printf("%s está %s.%n", marca, ligado ? "ligado" : "desligado"); }
}

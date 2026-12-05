public class ArCondicionado {
    private String marca;
    private int temperatura;
    private boolean ligado;

    public ArCondicionado(String marca, int temperatura, boolean ligado) {
        this.marca = marca;
        this.temperatura = Math.max(16, Math.min(30, temperatura));
        this.ligado = ligado;
    }

    public void ligar() { ligado = true; }

    public void desligar() { ligado = false; }

    public void aumentarTemperatura() { if (temperatura < 30) temperatura++; }

    public void diminuirTemperatura() { if (temperatura > 16) temperatura--; }

    public void exibirEstado() { System.out.println("marca: " + marca + " | " + "temperatura: " + temperatura + " | " + "ligado: " + ligado); }
}

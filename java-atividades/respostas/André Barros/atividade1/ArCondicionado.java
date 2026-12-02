public class ArCondicionado {
    private String marca;
    private int temperatura;
    private boolean ligado;
    public ArCondicionado(String marca, int temperatura) { this.marca = marca; this.temperatura = Math.max(16, Math.min(30, temperatura)); }
    public void ligar() { ligado = true; }
    public void desligar() { ligado = false; }
    public void aumentarTemperatura() { if (temperatura < 30) temperatura++; }
    public void diminuirTemperatura() { if (temperatura > 16) temperatura--; }
    public void exibirEstado() { System.out.printf("%s — %s, temperatura: %d °C%n", marca, ligado ? "ligado" : "desligado", temperatura); }
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado("Consul", 22);
        ar.ligar(); ar.aumentarTemperatura(); ar.diminuirTemperatura(); ar.exibirEstado(); ar.desligar(); ar.exibirEstado();
    }
}

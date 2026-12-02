class Dispositivo {
    private String marca; private boolean ligado;
    public Dispositivo(String marca) { this.marca = marca; }
    protected void marcarLigado(boolean ligado) { this.ligado = ligado; }
    public void ligar() { marcarLigado(true); System.out.println("Dispositivo ligado."); }
    public void desligar() { marcarLigado(false); System.out.println("Dispositivo desligado."); }
    public void exibirEstado() { System.out.printf("%s — %s%n", marca, ligado ? "ligado" : "desligado"); }
}
class Televisao extends Dispositivo {
    private int canal;
    public Televisao(String marca, int canal) { super(marca); this.canal = canal; }
    @Override public void ligar() { marcarLigado(true); System.out.println("Televisão ligada no canal " + canal); }
}
class Computador extends Dispositivo {
    private String sistemaOperacional;
    public Computador(String marca, String sistemaOperacional) { super(marca); this.sistemaOperacional = sistemaOperacional; }
    @Override public void ligar() { marcarLigado(true); System.out.println("Computador iniciando o sistema operacional " + sistemaOperacional); }
}
public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", 7); tv.ligar(); tv.exibirEstado(); tv.desligar(); tv.exibirEstado();
        Computador pc = new Computador("Dell", "Windows"); pc.ligar(); pc.exibirEstado(); pc.desligar();
    }
}

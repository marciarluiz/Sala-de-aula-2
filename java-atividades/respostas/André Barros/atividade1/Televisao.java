public class Televisao {
    private String marca;
    private int volume, canal;
    public Televisao(String marca, int volume, int canal) { this.marca = marca; this.volume = Math.max(0, Math.min(100, volume)); this.canal = canal; }
    public void aumentarVolume() { if (volume < 100) volume++; }
    public void diminuirVolume() { if (volume > 0) volume--; }
    public void mudarCanal(int novoCanal) { if (novoCanal > 0) canal = novoCanal; }
    public void exibirInformacoes() { System.out.printf("%s — volume %d, canal %d%n", marca, volume, canal); }
    public static void main(String[] args) {
        Televisao tv = new Televisao("LG", 50, 12);
        tv.aumentarVolume(); tv.aumentarVolume(); tv.diminuirVolume(); tv.mudarCanal(5); tv.exibirInformacoes();
    }
}

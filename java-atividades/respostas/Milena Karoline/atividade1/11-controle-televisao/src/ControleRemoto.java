public class ControleRemoto {
    private String modelo;
    private Televisao televisao;

    public ControleRemoto(String modelo, Televisao televisao) {
        this.modelo = modelo;
        this.televisao = televisao;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Televisao getTelevisao() {
        return televisao;
    }

    public void setTelevisao(Televisao televisao) {
        this.televisao = televisao;
    }

    public void aumentarVolume() {
        System.out.println("Controle " + modelo + ": aumentando o volume.");
        televisao.aumentarVolume();
    }

    public void diminuirVolume() {
        System.out.println("Controle " + modelo + ": diminuindo o volume.");
        televisao.diminuirVolume();
    }

    public void mudarCanal(int novoCanal) {
        System.out.println("Controle " + modelo + ": mudando o canal.");
        televisao.mudarCanal(novoCanal);
    }

    public void mudarCanal(Canal canal) {
        System.out.println("Controle " + modelo + ": mudando para o canal " + canal.getNome() + ".");
        televisao.mudarCanal(canal.getNumero());
    }

    @Override
    public String toString() {
        return "ControleRemoto [modelo=" + modelo + ", televisao=" + televisao + "]";
    }
}

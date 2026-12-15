public class Computador extends Dispositivo {
    private String sistemaOperacional;

    public Computador(String marca, boolean ligado, String sistemaOperacional) {
        super(marca, ligado);
        this.sistemaOperacional = sistemaOperacional;
    }

    @Override public void ligar() { super.ligar(); System.out.println("Computador iniciando o sistema operacional: " + sistemaOperacional); }
}

package Atividade8;

public class Lampada {
    private String cor;
    private int potencia;
    private boolean ligada;

    public Lampada(String cor, int potencia, boolean ligada){
        this.cor = cor;
        this.potencia = potencia;
        this.ligada = ligada;
    }
    public boolean ligar(){
        this.ligada = true;
        return true;
    }
    public boolean desligar(){
        this.ligada = false;
        return false;
    }
    public String mostrarEstado() {
        return "Lampada{" +
                "cor='" + cor + '\'' +
                ", potencia=" + potencia +
                ", ligada=" + ligada +
                '}';
    }
}

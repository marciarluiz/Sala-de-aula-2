public abstract class Dispositivo{
    private String marca;
    private boolean ligado;

    public Dispositivo(String marca, boolean ligado){
        this.marca = marca;
        this.ligado = ligado;
    }

    public abstract void ligar();

    public abstract void desligar();

    public abstract void exibirEstado();

    public boolean getLigado(){
        return ligado;
    }

    public boolean setLigado(boolean valor){
        return this.ligado = valor;
    }
}
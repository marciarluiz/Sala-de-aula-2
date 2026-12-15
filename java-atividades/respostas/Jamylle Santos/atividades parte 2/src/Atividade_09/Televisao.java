package Atividade_09;

public class Televisao extends Dispositivo {

    private int canal;

    // Construtor
    public Televisao(String marca, int canal) {
        super(marca);
        this.canal = canal;
    }

    // Getter e setter
    public int getCanal() {
        return canal;
    }

    public void setCanal(int canal) {
        this.canal = canal;
    }

    // Sobrescrita do método ligar
    @Override
    public void ligar() {
        super.ligar();
        System.out.println("Televisão ligada no canal " + canal);
    }

    @Override
    public void exibirEstado() {
        super.exibirEstado();
        System.out.println("Canal: " + canal);
    }
}

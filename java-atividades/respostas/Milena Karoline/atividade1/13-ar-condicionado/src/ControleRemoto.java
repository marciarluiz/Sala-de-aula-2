public class ControleRemoto {
    private String modelo;
    private ArCondicionado arCondicionado;

    public ControleRemoto(String modelo, ArCondicionado arCondicionado) {
        this.modelo = modelo;
        this.arCondicionado = arCondicionado;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public ArCondicionado getArCondicionado() {
        return arCondicionado;
    }

    public void setArCondicionado(ArCondicionado arCondicionado) {
        this.arCondicionado = arCondicionado;
    }

    public void ligar() {
        System.out.println("Controle " + modelo + ": ligando o ar-condicionado.");
        arCondicionado.ligar();
    }

    public void desligar() {
        System.out.println("Controle " + modelo + ": desligando o ar-condicionado.");
        arCondicionado.desligar();
    }

    public void aumentarTemperatura() {
        System.out.println("Controle " + modelo + ": aumentando a temperatura.");
        arCondicionado.aumentarTemperatura();
    }

    public void diminuirTemperatura() {
        System.out.println("Controle " + modelo + ": diminuindo a temperatura.");
        arCondicionado.diminuirTemperatura();
    }

    @Override
    public String toString() {
        return "ControleRemoto [modelo=" + modelo + ", arCondicionado=" + arCondicionado + "]";
    }
}

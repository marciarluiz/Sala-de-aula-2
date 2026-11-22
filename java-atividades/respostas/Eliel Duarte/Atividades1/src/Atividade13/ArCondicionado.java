package Atividade13;

public class ArCondicionado {
    private String marca;
    private int temperatura;
    private boolean ligado;

public ArCondicionado(String marca, int temperatura, boolean ligado){
    this.marca = marca;
    this.temperatura = temperatura;
    this.ligado = ligado;

}
public boolean ligar(){
   this.ligado = true;
    return this.ligado;
}
public boolean desligar(){
    this.ligado = false;
    return this.ligado;
}
public void aumentarTemperatura(){
    this.temperatura ++;
}
public void diminuirTemperatura(){
    this.temperatura --;
}
    public String exibir() {
        return "ArCondicionado{" +
                "marca='" + marca + '\'' +
                ", temperatura=" + temperatura +
                ", ligado=" + ligado +
                '}';
    }
}

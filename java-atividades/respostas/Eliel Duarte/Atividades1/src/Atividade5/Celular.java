package Atividade5;

public class Celular {
    private boolean ligado;
    private String marca;
    private String modelo;
    private double bateria;
    public Celular(String marca, String modelo, double bateria, boolean ligado){
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
        this.ligado = ligado;
    }
    public void exibirInformacoes(){
        System.out.println("Marca "+ marca);
        System.out.println("Modelo "+ modelo);
        System.out.println("Bateria "+ bateria);
        System.out.println("Ligado: " + ligado);
    }
    public void carregarBateria(double quantidade){


        if (quantidade <= 0){
            return ;
        }
        this.bateria += quantidade;
        if (this.bateria > 100){
            this.bateria = 100;
        }
    }
    public void ligar(){
        this.ligado = true;

    }




}

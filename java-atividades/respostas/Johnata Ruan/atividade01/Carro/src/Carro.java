
public class Carro{
    public String modelo;
    public String marca;
    public int ano;
    public boolean ligado;

    public Carro(String modelo,String marca, int ano, boolean ligado){
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.ligado = ligado;
    }

    public void ligar(){
        if(this.ligado == true){
            System.out.println("O carro já está ligado!");
        }
        this.ligado = true;
    }

    public void desligar(){
        if(this.ligado == false){
            System.out.println("O carro já está desligado!");
        }
        this.ligado = false;
    }

    public void exibirInformacoes(){
        System.out.println("Modelo : "+ this.modelo );
        System.out.println("Marca : "+ this.marca );
        System.out.println("Ano : "+ this.ano );
        System.out.println("Ligado : "+ this.ligado );
    }
}
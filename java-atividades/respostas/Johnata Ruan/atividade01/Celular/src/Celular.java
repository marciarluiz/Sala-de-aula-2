public class Celular {

    public String marca;
    public String modelo;
    public int bateria;

    public Celular(String marca, String modelo, int bateria){
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
    }

    public void ligar(){
        if(this.bateria != 0){
            System.out.println("O celular foi ligado, bateria de : " + bateria + "%");
        }
        System.out.println("O celular está com a bateria em 0% carregueo!");
    }

    public void carregar(){
        if(this.bateria < 100){
            System.out.println("Celular está carregando, bateria :" + this.bateria+ "%");
            for(int i = this.bateria; i <= 100; i++){
                System.out.println("Carregando, Bateria = " + i + "%");
                this.bateria = i;
            }
            System.out.println("Celular carregado, bateria :" + this.bateria + "%");
        }
        System.out.println("Celular já está carregado, bateria :" + this.bateria + "%");
    }

    public void exibirInformacoes(){
        System.out.println("Marca :" + this.marca);
        System.out.println("Modelo :" + this.modelo);
        System.out.println("Bateria :" + this.bateria);
    }
}

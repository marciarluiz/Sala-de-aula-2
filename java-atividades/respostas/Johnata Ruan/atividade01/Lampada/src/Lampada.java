public class Lampada{
    public String cor;
    public int potencia;
    public boolean ligada;

    public void ligar(){
        ligada = true;
    }
    public void desligar(){
        ligada = false;
    }
    public void mostrarEstado(){
        System.out.println("Cor :" + cor);
        System.out.println("PotêNnia :" + potencia);
        if(ligada){
            System.out.println("A lampada está ligada");
        }else{
            System.out.println("A lampada está desligada");
        }
    }

}
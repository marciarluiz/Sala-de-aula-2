public class ArCondicionado{
    public String marca;
    public int temperatura;
    public boolean ligado = false;

    public void ligar(){
        if(ligado){
            System.out.println("O Arcondicionado já estava ligado!");
        }
        ligado = true;
        System.out.println("O Ar Condicionado foi ligado!");
    }

    public void desligar(){
        if(!ligado){
            System.out.println("O Arcondicionado já estava desligado!");
        }else{
            ligado = false;
            System.out.println("O Ar Condicionado foi desligado!");
        }
        
    }

    public void aumentarTemperatura(){
        if(temperatura < 30){
            temperatura += 1;
            System.out.println("Temperatura aumentada : " + temperatura);
        }else{
            System.out.println("Temperatura já atingiu o maximo! " + temperatura);
        }
        
    }

    public void diminuirTemperatura(){
        if(temperatura >= 17){
            temperatura -= 1;
            System.out.println("Temperatura diminuida : " + temperatura);
        }else{
            System.out.println("Temperatura já atingiu o minimo! " + temperatura);
        }
        
    }
}
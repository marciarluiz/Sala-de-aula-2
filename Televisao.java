public class Televisao extends Dispositivo{
    
    private int canal;

    public Televisao(String marca, boolean ligado, int canal){
        super(marca,ligado);
        this.canal = canal;
    }

    @Override 
    public void ligar(){
        boolean ligado = getLigado();
        if(ligado){
            System.out.println("a televisão já estava ligada!");
        }else{
            setLigado(true);
            System.out.println("Televisão ligada no canal informado");
        } 
    }

    @Override 
    public void desligar(){
        boolean ligado = getLigado();
        if(!ligado){
            System.out.println("a televisão já estava desligada!");
        }else{
            setLigado(false);
            System.out.println("Televisão foi desligada!");
        } 
    }
    
    @Override 
    public void exibirEstado(){
        boolean ligado = getLigado();
        if(ligado){
            System.out.println("a televisão já estava ligada! no canal : " + canal);
        }else{
            System.out.println("a televisão esta desligada!");
        }
    }

}
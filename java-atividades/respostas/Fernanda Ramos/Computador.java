public class Computador extends Dispositivo{
    private String sistemaOperacional;

    public Computador(String marca, boolean ligado, String sistemaOperacional){
        super(marca,ligado);
        this.sistemaOperacional = sistemaOperacional;
    }

    @Override 
    public void ligar(){
        boolean ligado = getLigado();
        if(ligado){
            System.out.println("O computador já estava ligado!");
        }else{
            setLigado(true);
            System.out.println("Computador iniciando o sistema operacional");
        } 
    }

    @Override 
    public void desligar(){
        boolean ligado = getLigado();
        if(!ligado){
            System.out.println("O computador já estava desligado");
        }else{
            setLigado(false);
            System.out.println("Encerrando o sistema operacional");
        } 
    }
    
    @Override 
    public void exibirEstado(){
        boolean ligado = getLigado();
        if(ligado){
            System.out.println("O computador esta ligado com o sistema operacional : " + sistemaOperacional);
        }else{
            System.out.println("O computador esta desligado!");
        }
    }
}

public class Carro extends Veiculo{
    private int numeroDePortas;

    public Carro(String marca, String modelo, int ano, int numeroDePortas){

        super(marca,modelo,ano);
        this.numeroDePortas = numeroDePortas;
    }

    @Override 
    public void ligar(){
        System.out.println("Carro ligado!");
    }

    @Override 
    public void exibirInformacoes(){
        super.exibirInformacoes();
        System.out.println("Numero de Portas : " + numeroDePortas);
    }
}

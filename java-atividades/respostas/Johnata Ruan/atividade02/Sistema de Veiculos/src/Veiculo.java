public class Veiculo {
    private String marca;
    private String modelo;
    private int ano;

    public Veiculo(String marca, String modelo, int ano){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;

    }

    public void ligar(){
        System.out.println("ligando ...");
    }

    public void exibirInformacoes(){
        System.err.println("Nome : " + marca);
        System.err.println("Modelo : " + modelo);
        System.err.println("Ano : " + ano);
    }
}

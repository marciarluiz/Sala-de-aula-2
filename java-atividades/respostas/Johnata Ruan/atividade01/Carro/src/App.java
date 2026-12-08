public class App {
    public static void main(String[] args) throws Exception {
        
        Carro carro1 = new Carro("Chevette","Chevrolet",1998,true);
        Carro carro2 = new Carro("Classic","Chevrolet",2005,false);

        carro1.exibirInformacoes();
        carro1.ligar();
        carro1.desligar();
        carro1.exibirInformacoes();


        carro2.exibirInformacoes();
        carro2.desligar();
        carro2.ligar();
        carro2.exibirInformacoes();
    }
}

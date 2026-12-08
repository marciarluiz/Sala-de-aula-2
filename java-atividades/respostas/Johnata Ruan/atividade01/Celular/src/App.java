public class App {
    public static void main(String[] args) throws Exception {
        
        Celular celular1 = new Celular("Xiaomi","POCO X7 PRO",80);
        Celular celular2 = new Celular("Samsung","S23",0);
        Celular celular3 = new Celular("Apple","Iphone",100);

        celular1.exibirInformacoes();
        celular2.exibirInformacoes();
        celular3.exibirInformacoes();

        celular1.ligar();
        celular1.carregar();

        celular2.ligar();
        celular2.carregar();


        celular3.ligar();
        celular3.carregar();


    }
}

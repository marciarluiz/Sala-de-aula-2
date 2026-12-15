public class ContaCorrente extends ContaBancaria{
    
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque){
        super(titular,saldo);
        this.taxaSaque = taxaSaque;
    }

    @Override 
    public double sacar(double saque){
        double saldo = getSaldo();
        double taxaSacar = saque * (taxaSaque / 100);

        if(saque > saldo){
            System.out.println("Saldo insulficiente!");
            System.out.println("Saldo Atual : " + saldo);
            return saldo;
        }else{
            System.out.println("Valor do saldo : " + saldo);
            System.out.println("Taxa para realizar o saque :" + taxaSacar);
            System.out.println("Valor do saldo pós saque: " + (saldo - saque - taxaSacar));
            return saldo -= saque;
        }
    }
}

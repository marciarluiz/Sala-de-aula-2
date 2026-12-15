public class ContaBancaria{
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }

    public double depositar(double deposito){
        System.out.println("Valor do saldo : " + saldo);
        System.out.println("Valor do saldo pós deposito: " + (saldo + deposito));
        return this.saldo += deposito;
    }

    public double sacar(double saque){

        if(saque > saldo){
            System.out.println("Saldo insulficiente!");
            System.out.println("Saldo Atual : " + saldo);
            return saldo;
        }else{
            System.out.println("Valor do saldo : " + saldo);
            System.out.println("Valor do saldo pós saque: " + (saldo - saque));
            return this.saldo -= saque;
        }
    }

    public void exibirSaldo(){
        System.out.println("Saldo Atual : " + saldo);
    }

    public double getSaldo(){
        return saldo;
    }
}
public class ContaBancaria {

    public String titular;
    public int numeroConta;
    public double saldo;

    public void depositar(double valorDeposito){
        saldo = saldo + valorDeposito;
    }

    public void sacar(double valorSaque){
        if(valorSaque > saldo){
            System.out.println("Saldo insulficiênte :" + saldo);
        }
        saldo -= valorSaque;
    }

    public void exibirSaldo(){
        System.out.println("O titular: "+ titular);
        System.out.println("Possui o saldo de : "+ saldo);
    }
}

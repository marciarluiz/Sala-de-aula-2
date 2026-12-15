package atividade1;

public class ContaBancaria {
    String titular;
    int numeroConta;
    double saldo;

public void depositar(double valor){
    saldo = saldo + valor;
}
public void sacar(double valor){
    if (saldo >= valor)
    saldo = saldo - valor;
    else {
        System.out.println("Saldo Insuficiente!");
    } 
}
public void exibirSaldo(){
    System.out.println("Titular: " + titular);
    System.out.println("Número da conta: " + numeroConta);
    System.out.println ("Seu saldo atual é: R$" + saldo);
}
public static void main(String[] args){
    ContaBancaria conta1 = new ContaBancaria();
    
    conta1.titular = "Laura";
    conta1.numeroConta = 2503;
    conta1.saldo = 600;

    conta1.depositar(600);
    conta1.sacar(200);
    
    conta1.exibirSaldo();
}
}
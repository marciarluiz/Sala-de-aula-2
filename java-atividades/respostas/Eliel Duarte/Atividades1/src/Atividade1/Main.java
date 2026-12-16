package Atividade1;

public class Main {

    public static void main(String[] args) {
        ContaBancaria Conta1 = new ContaBancaria("Gabryel",12);
        Conta1.depositar(12);

        System.out.println(Conta1.getSaldo());
    }
}

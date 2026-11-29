
package atividadee5;

public class Main {
    public static void main(String[] args) {

        ContaCorrente corrente =
            new ContaCorrente("Ana", 1000.0, 5.0);

        ContaPoupanca poupanca =
            new ContaPoupanca("Maria", 1500.0, 0.02);

        System.out.println("=== CONTA CORRENTE ===");
        corrente.depositar(200);
        corrente.sacar(100);
        corrente.exibirSaldo();

        System.out.println("\n=== CONTA POUPANÇA ===");
        poupanca.depositar(300);
        poupanca.sacar(100);
        poupanca.exibirSaldo();
    }
}

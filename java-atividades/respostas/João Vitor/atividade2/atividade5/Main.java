/*
 * Atividade 5 - Depósitos e saques nas duas contas.
 */
public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("João Vitor Pereira Maciel", 2300.00, 6.25);
        ContaPoupanca poupanca = new ContaPoupanca("Laura Mendes", 1875.00, 0.65);

        corrente.depositar(650.00);
        corrente.sacar(275.00);
        corrente.exibirSaldo();

        poupanca.depositar(320.00);
        poupanca.sacar(180.00);
        poupanca.exibirSaldo();
    }
}

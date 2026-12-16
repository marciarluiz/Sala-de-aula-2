public class Main {
    
    public static void main(String[] args) {
        // Criando os objetos individualmente, sem vetores ou listas
        ContaCorrente contaCorrente = new ContaCorrente("Ana Silva", 1000.0, 5.0);
        ContaPoupanca contaPoupanca = new ContaPoupanca("Carlos Souza", 2000.0, 0.01);

        System.out.println("=== TESTE CONTA CORRENTE ===");
        contaCorrente.exibirSaldo();
        contaCorrente.depositar(300.0);
        contaCorrente.sacar(200.0); // Vai sacar 200 + 5 de taxa
        contaCorrente.exibirSaldo();

        System.out.println("\n=== TESTE CONTA POUPANÇA ===");
        contaPoupanca.exibirSaldo();
        contaPoupanca.depositar(500.0);
        contaPoupanca.sacar(400.0); // Sem cobrança de taxa
        contaPoupanca.exibirSaldo();
    }
}
    


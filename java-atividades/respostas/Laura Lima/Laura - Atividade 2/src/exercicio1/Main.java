package exercicio1;

public class Main {
    public static void main(String[] args) {
        Gerente g = new Gerente("Carlos", 5000.00, 1500.00);
        Vendedor v = new Vendedor("Fernanda", 2200.00, 800.00);

        g.exibirDados();
        v.exibirDados();
    }
} 

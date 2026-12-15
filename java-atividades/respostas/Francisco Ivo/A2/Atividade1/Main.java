
public class Main {
    public static void main(String[] args) {

        Gerente gerente = new Gerente("Carlos", 3000, 1000);
        Vendedor vendedor = new Vendedor("Joao", 2000, 500);

        System.out.println("GERENTE");
        gerente.exibirDados();

        System.out.println("VENDEDOR");
        vendedor.exibirDados();
    }
}

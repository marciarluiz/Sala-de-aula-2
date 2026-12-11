public class Main {
    public static void main(String[] args) {
        Gerente g = new Gerente("Carlos", 3500, 800);
        Vendedor v = new Vendedor("Rita", 1800, 400);
        g.exibirDados(); v.exibirDados();
    }
}

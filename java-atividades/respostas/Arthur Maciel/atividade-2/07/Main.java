public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro("Clean Code", 2008, "Robert C. Martin");
        Livro l2 = new Livro("Entendendo Algoritmos", 2017, "Aditya Bhargava");
        Revista r1 = new Revista("Ciencia Hoje", 2025, 412);
        Revista r2 = new Revista("Superinteressante", 2026, 480);

        l1.exibirInformacoes();
        l2.exibirInformacoes();
        r1.exibirInformacoes();
        r2.exibirInformacoes();
    }
}
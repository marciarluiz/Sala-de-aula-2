public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro("Dom Casmurro", "Machado de Assis", 256);
        Livro l2 = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 96);
        Livro l3 = new Livro("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 264);

        l1.mostrarDetalhes();
        l2.mostrarDetalhes();
        l3.mostrarDetalhes();

        l1.abrirLivro();
        l1.mostrarDetalhes();
        l1.fecharLivro();
        l2.abrirLivro();
    }
}

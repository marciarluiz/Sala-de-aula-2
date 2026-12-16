public class Main {
    public static void main(String[] args) {
        Livro memorias = new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 208);
        Livro revolucao = new Livro("A Revolução dos Bichos", "George Orwell", 152);
        Livro hobbit = new Livro("O Hobbit", "J.R.R. Tolkien", 336);
        memorias.mostrarDetalhes();
        revolucao.mostrarDetalhes();
        hobbit.mostrarDetalhes();
        memorias.abrirLivro();
        memorias.mostrarDetalhes();
        memorias.fecharLivro();
        hobbit.abrirLivro();
    }
}

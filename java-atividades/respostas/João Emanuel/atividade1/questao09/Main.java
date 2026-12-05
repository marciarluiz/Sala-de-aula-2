public class Main {
    public static void main(String[] args) {
        Livro a = new Livro("O Cortiço", "Aluísio Azevedo", 240);
        Livro b = new Livro("Dom Casmurro", "Machado de Assis", 256);
        Livro c = new Livro("Vidas Secas", "Graciliano Ramos", 176);
        a.mostrarDetalhes(); a.abrirLivro(); a.fecharLivro();
        b.mostrarDetalhes(); b.abrirLivro(); b.fecharLivro();
        c.mostrarDetalhes(); c.abrirLivro(); c.fecharLivro();
    }
}

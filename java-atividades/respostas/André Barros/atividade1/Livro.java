public class Livro {
    private String titulo, autor;
    private int numeroPaginas;
    private boolean aberto;
    public Livro(String titulo, String autor, int numeroPaginas) { this.titulo = titulo; this.autor = autor; this.numeroPaginas = numeroPaginas; }
    public void abrirLivro() { aberto = true; System.out.println("Abrindo " + titulo + "."); }
    public void fecharLivro() { aberto = false; System.out.println("Fechando " + titulo + "."); }
    public void mostrarDetalhes() { System.out.printf("%s, de %s (%d páginas) — %s%n", titulo, autor, numeroPaginas, aberto ? "aberto" : "fechado"); }
    public static void main(String[] args) {
        Livro l1 = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 96);
        Livro l2 = new Livro("Dom Casmurro", "Machado de Assis", 256);
        Livro l3 = new Livro("A Hora da Estrela", "Clarice Lispector", 88);
        l1.mostrarDetalhes(); l1.abrirLivro(); l1.mostrarDetalhes(); l1.fecharLivro();
        l2.mostrarDetalhes(); l2.abrirLivro(); l2.fecharLivro(); l3.mostrarDetalhes(); l3.abrirLivro(); l3.fecharLivro();
    }
}

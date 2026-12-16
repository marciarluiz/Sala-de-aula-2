public class Main {
    public static void main(String[] args) {
        Livro memorias = new Livro("Memórias Póstumas de Brás Cubas", 1899, "Machado de Assis");
        Livro hobbit = new Livro("O Hobbit", 1937, "J.R.R. Tolkien");
        Revista ciencia = new Revista("Ciência Hoje", 2025, 412);
        Revista superinteressante = new Revista("Superinteressante", 2026, 470);
        memorias.exibirInformacoes();
        hobbit.exibirInformacoes();
        ciencia.exibirInformacoes();
        superinteressante.exibirInformacoes();
    }
}

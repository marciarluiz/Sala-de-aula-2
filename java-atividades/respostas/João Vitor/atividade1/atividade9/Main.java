public class Main {
    public static void main(String[] args) {
        Livro capitaes = new Livro("Capitães da Areia", "Jorge Amado", 280);
        Livro alice = new Livro("Alice no País das Maravilhas", "Lewis Carroll", 160);
        Livro cemAnos = new Livro("Cem Anos de Solidão", "Gabriel García Márquez", 432);

        capitaes.mostrarDetalhes();
        alice.mostrarDetalhes();
        cemAnos.mostrarDetalhes();

        capitaes.abrirLivro();
        capitaes.mostrarDetalhes();
        capitaes.fecharLivro();
    }
}

// Atividade 9 - livro que abre e fecha
public class Livro {
    String titulo;
    String autor;
    int numeroPaginas;
    boolean aberto;

    Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.aberto = false;
    }

    void abrirLivro() {
        if (aberto) {
            System.out.println("\"" + titulo + "\" já está aberto.");
        } else {
            aberto = true;
            System.out.println("Você abriu \"" + titulo + "\". Boa leitura!");
        }
    }

    void fecharLivro() {
        if (!aberto) {
            System.out.println("\"" + titulo + "\" já está fechado.");
        } else {
            aberto = false;
            System.out.println("Você fechou \"" + titulo + "\" e guardou na estante.");
        }
    }

    void mostrarDetalhes() {
        System.out.printf("\"%s\", de %s - %d páginas (%s)%n", titulo, autor,
                numeroPaginas, aberto ? "aberto" : "fechado");
    }
}

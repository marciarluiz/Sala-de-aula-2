public class Main {
    public static void main(String[] args) throws Exception {
        Livro livro = new Livro("Harry potter", 1990, "Pereira");
        Revista revista = new Revista("PlayBoy", 2000, 5);

        livro.exibirInformacoes();
        livro.calcularPrazoDeEmprestimo();

        revista.exibirInformacoes();
        revista.calcularPrazoDeEmprestimo();
    }
}

/*
                  +--------------------------------------+
                  |          MaterialBiblioteca          |
                  +--------------------------------------+
                  | - titulo: String                     |
                  | - anoPublicacao: int                  |
                  +--------------------------------------+
                  | + MaterialBiblioteca(titulo: String, |
                  |   anoPublicacao: int)                |
                  | + exibirInformacoes(): void          |
                  | + calcularPrazoDeEmprestimo(): void  |
                  +--------------------------------------+
                                  △
                         +--------+--------+
                         |                 |
              +---------------------+  +---------------------+
              |        Livro       |  |       Revista       |
              +---------------------+  +---------------------+
              | - autor: String    |  | - edicao: int       |
              +---------------------+  +---------------------+
              | + Livro(titulo:    |  | + Revista(titulo:   |
              |   String,          |  |   String,           |
              |   anoPublicacao:   |  |   anoPublicacao:    |
              |   int, autor:      |  |   int, edicao: int) |
              |   String)          |  |                     |
              | + exibirInformacoes|  | + exibirInformacoes |
              |   (): void         |  |   (): void          |
              | + calcularPrazoDe  |  | + calcularPrazoDe   |
              |   Emprestimo():    |  |   Emprestimo():     |
              |   void             |  |   void              |
              +---------------------+  +---------------------+

Legenda:
+ = public
- = private
# = protected

Relacionamentos:
Livro extends MaterialBiblioteca
Revista extends MaterialBiblioteca

*/
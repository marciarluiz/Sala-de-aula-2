public class Main {
    public static void main(String[] args) {
        // Multiplicidade 1 -- 0..* : um usuario pode ter 0 ou varios emprestimos;
        // cada emprestimo pertence a um unico usuario (1).
        Usuario usuario = new Usuario("Ana", 1);
        Usuario usuarioSemEmprestimo = new Usuario("Bruno", 2);
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

        Emprestimo emprestimo1 = new Emprestimo(101, "Dom Casmurro", usuario);
        Emprestimo emprestimo2 = new Emprestimo(102, "O Cortico", usuario);

        usuario.exibir();
        emprestimo1.exibir();
        emprestimo2.exibir();
        biblioteca.registrarEmprestimo(emprestimo1);
        biblioteca.registrarEmprestimo(emprestimo2);

        // Bruno nao tem nenhum emprestimo: 0 emprestimos tambem e valido (0..*).
        usuarioSemEmprestimo.exibir();
        System.out.println("Bruno nao possui emprestimos no momento.");
    }
}

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Emprestimo {
    private String tituloLivro;
    private Usuario usuario; // Multiplicidade 1: cada empréstimo pertence a um único usuário

    public Emprestimo(String tituloLivro, Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("O empréstimo deve estar associado a um usuário.");
        }
        this.tituloLivro = tituloLivro;
        this.usuario = usuario;
    }

    public String getTituloLivro() {
        return tituloLivro;
    }

    public Usuario getUsuario() {
        return usuario;
    }
}

class Usuario {
    private String nome;
    private List<Emprestimo> emprestimos; // Multiplicidade 0..*: começa vazio (0) e pode receber vários (*)

    public Usuario(String nome) {
        this.nome = nome;
        this.emprestimos = new ArrayList<>();
    }

    public void realizarEmprestimo(String tituloLivro) {
        Emprestimo novoEmprestimo = new Emprestimo(tituloLivro, this);
        this.emprestimos.add(novoEmprestimo);
    }

    public List<Emprestimo> getEmprestimos() {
        return Collections.unmodifiableList(emprestimos);
    }

    public void exibirResumo() {
        System.out.println("Usuário: " + nome + " | Empréstimos ativos/registrados: " + emprestimos.size());
        for (Emprestimo emp : emprestimos) {
            System.out.println("  - " + emp.getTituloLivro());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Gustavo Luiz");
        usuario.exibirResumo(); // 0 empréstimos

        usuario.realizarEmprestimo("Sistemas Orientados a Objetos com Java");
        usuario.realizarEmprestimo("Engenharia de Software");
        usuario.exibirResumo(); // 2 empréstimos (parte de 0..*)
    }
}
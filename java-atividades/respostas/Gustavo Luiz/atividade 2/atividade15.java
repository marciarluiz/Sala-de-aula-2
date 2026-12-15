import java.util.ArrayList;
import java.util.List;

// Representa uma classe modelada em UML com atributos privados (-) e métodos públicos (+)
class Curso {
    private String codigo;
    private String titulo;
    private List<Aluno> alunosMatriculados;

    public Curso(String codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.alunosMatriculados = new ArrayList<>();
    }

    public void matricular(Aluno aluno) {
        if (aluno != null && !alunosMatriculados.contains(aluno)) {
            alunosMatriculados.add(aluno);
        }
    }

    public void listarAlunos() {
        System.out.println("Curso: " + codigo + " - " + titulo);
        for (Aluno aluno : alunosMatriculados) {
            System.out.println("  * " + aluno.getNome());
        }
    }
}

class Aluno {
    private String nome;

    public Aluno(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}

public class Main {
    public static void main(String[] args) {
        Curso pooJava = new Curso("POO-01", "Programação Orientada a Objetos em Java");
        pooJava.matricular(new Aluno("Gustavo Luiz"));
        pooJava.listarAlunos();
    }
}
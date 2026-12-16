public class Aluno {
    // Atributos privados (-)
    private String nome;
    private int matricula;

    public Aluno(String nome, int matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    // Método público (+) que retorna String
    public String getNome() {
        return this.nome;
    }

    // Método público (+) sem retorno (void)
    public void estudar() {
        System.out.println(this.nome + " está estudando.");
    }

    public static void main(String[] args) {
        Aluno aluno = new Aluno("Gustavo Luiz", 202601);
        System.out.println("Aluno: " + aluno.getNome());
        aluno.estudar();
    }
}
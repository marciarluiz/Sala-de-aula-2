package Atividade_07;

public class Revista extends MaterialBiblioteca {

    private int edicao;

    // Construtor
    public Revista(String titulo, int anoPublicacao,
                   int edicao) {
        super(titulo, anoPublicacao);
        this.edicao = edicao;
    }

    // Getter e setter
    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }

    // Prazo de empréstimo de 7 dias
    @Override
    public int calcularPrazoEmprestimo() {
        return 7;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Edição: " + edicao);
    }
}

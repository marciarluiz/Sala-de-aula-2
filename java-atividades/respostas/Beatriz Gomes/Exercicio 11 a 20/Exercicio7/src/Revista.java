public class Revista extends MaterialBiblioteca {
    private int edicao;

    public Revista(String titulo, int anoPublicacao, int edicao) {
        super(titulo, anoPublicacao);
        this.edicao = edicao;
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 7; // Revistas podem ser emprestadas por 7 dias
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Edição: " + edicao);
        System.out.println("Prazo de Empréstimo: " + calcularPrazoEmprestimo() + " dias");
    }
}
    


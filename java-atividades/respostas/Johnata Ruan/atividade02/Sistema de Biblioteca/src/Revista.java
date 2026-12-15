public class Revista extends MaterialBiblioteca{
    private int edicao;
    
    public Revista(String titulo,int anoPublicacao,int edicao){
        super(titulo,anoPublicacao);
        this.edicao = edicao;
    }

    @Override
    public void exibirInformacoes(){
        super.exibirInformacoes();
        System.out.println("Edição  : "+ edicao);
    }

    @Override
    public void calcularPrazoDeEmprestimo(){
        System.out.println("A Revista pode ser emprestada por 7 dias");
    }
}

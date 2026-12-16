public class Livro extends MaterialBiblioteca{
    private String autor;
    
    public Livro(String titulo,int anoPublicacao,String autor){
        super(titulo,anoPublicacao);
        this.autor = autor;
    }

    @Override
    public void exibirInformacoes(){
        super.exibirInformacoes();
        System.out.println("Autor : "+ autor);
    }

    @Override
    public void calcularPrazoDeEmprestimo(){
        System.out.println("O livro pode ser emprestado por 14 dias");
    }
}

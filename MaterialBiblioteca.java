public abstract class MaterialBiblioteca {
    private String titulo;
    private int anoPublicacao;

    public MaterialBiblioteca(String titulo, int anoPublicacao){
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
    }

    public void exibirInformacoes(){
        System.out.println("Titulo : "+ titulo);
        System.out.println("Ano de publicação : "+ anoPublicacao);
    }

    public void calcularPrazoDeEmprestimo(){

    }
}
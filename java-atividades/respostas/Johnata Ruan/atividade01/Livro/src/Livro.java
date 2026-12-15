public class Livro {
    public String titulo;
    public String autor;
    public int numeroPaginas;
    public boolean aberto = false;

    public void mostrarDetalhes(){
        System.out.println("Titulo : "+ titulo);
        System.out.println("Autor : "+ autor);
        System.out.println("Numero de páginas : "+ numeroPaginas);
    }
    public void abrir(){
        if(aberto){
            System.out.println("O livro já está aberto!");
        }
        System.out.println("O livro foi aberto!");
        aberto = true;
    }
    public void fechar(){
        if(!aberto){
            System.out.println("O livro já está fechado!");
        }
        System.out.println("O livro foi fechado!");
        aberto = false;
    }

}

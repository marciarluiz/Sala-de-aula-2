package Atividade9;

public class Main {
    public static void main(String[] args){

        Livro livro1 = new Livro("Crime e Castigo","Dostoevisk",710, false);
        Livro livro2 = new Livro("As cronicas de gelo e fogo","GRR Martin",450, true);
        Livro livro3 = new Livro("Metamorfose"," Franzkafka",105, false);

        livro1.abrirLivro();
        livro2.fecharLivro();

        System.out.println(livro1.mostrarDetalhes());
        System.out.println(livro2.mostrarDetalhes());
        System.out.println(livro3.mostrarDetalhes());

    }


}

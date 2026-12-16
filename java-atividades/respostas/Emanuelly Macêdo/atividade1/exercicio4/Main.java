package atividade1.exercicio4;

class Main {
    public static void main(String[] args) {

        Notebook produto1 = new Notebook("Notebook", 3000, 5);
        Notebook produto2 = new Notebook("Mouse", 50, 10);
        Notebook produto3 = new Notebook("Teclado", 100, 8);

        produto1.aplicarDesconto(10);

        produto1.exibirProduto();
        produto2.exibirProduto();
        produto3.exibirProduto();
    
}
}
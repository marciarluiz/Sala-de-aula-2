package Estoque;
public class Main {
    public static void main(String[] args) {

        // Criando dois objetos da classe Estoque
        Estoque estoque1 = new Estoque("Notebook", 2500.00, 10);
        Estoque estoque2 = new Estoque("Mouse", 50.00, 20);

        // Mostrando o estoque inicial
        System.out.println("ESTOQUE INICIAL:");
        estoque1.mostrarEstoque();
        estoque2.mostrarEstoque();

        // Adicionando produtos
        estoque1.adicionarEstoque(5);
        estoque2.adicionarEstoque(10);

        // Retirando produtos
        estoque1.retirarEstoque(3);
        estoque2.retirarEstoque(5);

        // Tentando retirar mais produtos do que existe
        estoque1.retirarEstoque(20);

        // Mostrando o estoque atualizado
        System.out.println("ESTOQUE ATUALIZADO:");
        estoque1.mostrarEstoque();
        estoque2.mostrarEstoque();
    }
}

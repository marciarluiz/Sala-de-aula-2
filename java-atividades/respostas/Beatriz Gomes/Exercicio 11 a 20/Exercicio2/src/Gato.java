public class Gato extends Animal {
    private String cor;

    public Gato(String nome, int idade, String cor) {
        super(nome, idade);
        this.cor = cor;
    }
    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;

    }
    @Override 
    public void emitirSom() {
        System.out.println("O gato faz: miau miau.");

    }
    @Override 
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Cor:" + cor);
        System.out.println("Som:");
        emitirSom();
    }
    
}

public class Resultado {
    private double valor;
    private boolean sucesso;
    private String mensagem;

    public Resultado(double valor) {
        this.valor = valor;
        this.sucesso = true;
        this.mensagem = "Operacao realizada com sucesso.";
    }

    public Resultado(String mensagem) {
        this.valor = 0;
        this.sucesso = false;
        this.mensagem = mensagem;
    }

    public double getValor() {
        return valor;
    }

    public boolean isSucesso() {
        return sucesso;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void mostrarResultado() {
        if (sucesso) {
            System.out.println("Resultado: " + valor);
        } else {
            System.out.println("Erro: " + mensagem);
        }
    }

    @Override
    public String toString() {
        if (sucesso) {
            return "Resultado [valor=" + valor + "]";
        }
        return "Resultado [erro=" + mensagem + "]";
    }
}

// ===== Main.java =====
class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(150.00, "joao@email.com");
        PagamentoCartao cartao = new PagamentoCartao(1200.00, 6);

        pix.processarPagamento();
        pix.exibirComprovante();

        System.out.println();
        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}

// ===== Pagamento.java =====
class Pagamento {
    private double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void processarPagamento() {
        System.out.println("Pagamento realizado");
    }

    public void exibirComprovante() {
        System.out.println("=== Comprovante ===");
        System.out.println("Valor: R$ " + String.format("%.2f", valor));
    }
}

// ===== PagamentoCartao.java =====
class PagamentoCartao extends Pagamento {
    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = numeroParcelas;
    }

    public int getNumeroParcelas() {
        return numeroParcelas;
    }

    public void setNumeroParcelas(int numeroParcelas) {
        this.numeroParcelas = numeroParcelas;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via cartão realizado");
    }

    @Override
    public void exibirComprovante() {
        super.exibirComprovante();
        System.out.println("Forma de pagamento: Cartão");
        System.out.println("Parcelas: " + numeroParcelas + "x de R$ "
                + String.format("%.2f", getValor() / numeroParcelas));
    }
}

// ===== PagamentoPix.java =====
class PagamentoPix extends Pagamento {
    private String chavePix;

    public PagamentoPix(double valor, String chavePix) {
        super(valor);
        this.chavePix = chavePix;
    }

    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via Pix realizado");
    }

    @Override
    public void exibirComprovante() {
        super.exibirComprovante();
        System.out.println("Forma de pagamento: Pix");
        System.out.println("Chave Pix: " + chavePix);
    }
}

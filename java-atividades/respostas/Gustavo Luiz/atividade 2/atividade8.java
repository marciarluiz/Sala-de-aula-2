public class Pagamento {
    private double valor;

    public Pagamento(double valor) {
        this.valor = Math.max(0.0, valor);
    }

    public boolean processarPagamento() {
        if (this.valor > 0) {
            System.out.printf("Pagamento de R$ %.2f processado.%n", this.valor);
            return true;
        }
        System.out.println("Valor de pagamento inválido.");
        return false;
    }

    public void exibirComprovante() {
        System.out.println("=== COMPROVANTE DE PAGAMENTO ===");
        System.out.printf("Valor total: R$ %.2f%n", this.valor);
        System.out.println("================================");
    }

    public double getValor() {
        return valor;
    }
}

public class PagamentoPix extends Pagamento {
    private String chavePix;

    public PagamentoPix(double valor, String chavePix) {
        super(valor);
        this.chavePix = chavePix;
    }

    @Override
    public boolean processarPagamento() {
        if (getValor() > 0 && chavePix != null && !chavePix.isBlank()) {
            System.out.printf("Pagamento via Pix de R$ %.2f enviado para a chave '%s'.%n",
                    getValor(), this.chavePix);
            return true;
        }
        System.out.println("Falha ao processar pagamento via Pix: verifique o valor e a chave Pix.");
        return false;
    }

    @Override
    public void exibirComprovante() {
        System.out.println("=== COMPROVANTE DE PAGAMENTO PIX ===");
        System.out.println("Método: Pix (instantâneo)");
        System.out.println("Chave Pix: " + this.chavePix);
        System.out.printf("Valor pago: R$ %.2f%n", getValor());
        System.out.println("====================================");
    }

    public String getChavePix() {
        return chavePix;
    }
}

public class PagamentoCartao extends Pagamento {
    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = Math.max(1, numeroParcelas);
    }

    @Override
    public boolean processarPagamento() {
        if (getValor() > 0 && this.numeroParcelas >= 1) {
            double valorParcela = getValor() / this.numeroParcelas;
            System.out.printf("Pagamento no cartão de R$ %.2f autorizado em %dx de R$ %.2f.%n",
                    getValor(), this.numeroParcelas, valorParcela);
            return true;
        }
        System.out.println("Falha ao processar pagamento no cartão: dados inválidos.");
        return false;
    }

    @Override
    public void exibirComprovante() {
        double valorParcela = getValor() / this.numeroParcelas;
        System.out.println("=== COMPROVANTE DE PAGAMENTO CARTÃO ===");
        System.out.println("Método: Cartão");
        System.out.printf("Valor total: R$ %.2f%n", getValor());
        System.out.printf("Parcelamento: %dx de R$ %.2f%n", this.numeroParcelas, valorParcela);
        System.out.println("=======================================");
    }

    public int getNumeroParcelas() {
        return numeroParcelas;
    }
}

public class SistemaPagamentos {
    public static void main(String[] args) {
        Pagamento pagamentoPix = new PagamentoPix(180.00, "financeiro@loja.com.br");
        Pagamento pagamentoCartao = new PagamentoCartao(600.00, 3);

        System.out.println("--- Processamento ---");
        pagamentoPix.processarPagamento();
        pagamentoCartao.processarPagamento();

        System.out.println("\n--- Comprovantes ---");
        pagamentoPix.exibirComprovante();
        pagamentoCartao.exibirComprovante();
    }
}

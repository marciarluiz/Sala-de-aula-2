public class Main {
    public static void main(String[] args) throws Exception {
        PagamentoPix pix = new PagamentoPix(1000, "12342312321");
        PagamentoCartao cartao = new PagamentoCartao(500, 3);

        pix.processarPagamento();
        pix.exibirComprovante();


        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}

/*
                    +--------------------------------------+
                    |              Pagamento               |
                    |             <<abstract>>              |
                    +--------------------------------------+
                    | - valor: double                      |
                    +--------------------------------------+
                    | + Pagamento(valor: double)            |
                    | + processarPagamento(): void          |
                    | + exibirComprovante(): void           |
                    | + getValor(): double                 |
                    +--------------------------------------+
                                  △
                         +--------+--------+
                         |                 |
              +---------------------+  +----------------------+
              |    PagamentoPix     |  |   PagamentoCartao    |
              +---------------------+  +----------------------+
              | - chavePix: String  |  | - numeroParcelas:int |
              +---------------------+  +----------------------+
              | + PagamentoPix(     |  | + PagamentoCartao(   |
              |   valor: double,    |  |   valor: double,     |
              |   chavePix: String) |  |   numeroParcelas:int)|
              | + processarPaga-    |  | + processarPaga-     |
              |   mento(): void     |  |   mento(): void      |
              | + exibirComprovante |  | + exibirComprovante  |
              |   (): void          |  |   (): void           |
              +---------------------+  +----------------------+

Legenda:
+ = public
- = private
# = protected

Relacionamentos:
PagamentoPix extends Pagamento
PagamentoCartao extends Pagamento

<<abstract>> = classe abstrata
*/
public class ContaPolpanca extends ContaBancaria{

    private double taxaRendimento;

    public ContaPolpanca (String titular, double saldo, double taxaRendimento){
        super(titular,saldo);
        this.taxaRendimento = taxaRendimento;
    }


}
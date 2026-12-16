public class Main {
    public static void main(String[] args) throws Exception {
        
        ContaCorrente conta1 = new ContaCorrente("Geraldo", 1000, 10);

        ContaPolpanca conta2 = new ContaPolpanca("Rodolpho", 7000, 5);

        conta1.depositar(500);
        conta1.sacar(200);

        conta2.depositar(700);
        conta2.sacar(400);
        
    }
}

/*
                         +--------------------------------+
                         |          ContaBancaria        |
                         +--------------------------------+
                         | - titular: String              |
                         | - saldo: double                |
                         +--------------------------------+
                         | + ContaBancaria(titular:       |
                         |   String, saldo: double)       |
                         | + depositar(deposito: double): |
                         |   double                       |
                         | + sacar(saque: double): double |
                         | + exibirSaldo(): void          |
                         | + getSaldo(): double           |
                         +--------------------------------+
                                      △
                             +--------+--------+
                             |                 |
              +-------------------------+  +-------------------------+
              |       ContaCorrente     |  |      ContaPolpanca      |
              +-------------------------+  +-------------------------+
              | - taxaSaque: double     |  | - taxaRendimento: double|
              +-------------------------+  +-------------------------+
              | + ContaCorrente(...)    |  | + ContaPolpanca(...)    |
              | + sacar(saque: double): |  +-------------------------+
              |   double                |
              +-------------------------+

Legenda:
+ = public
- = private
# = protected

Relacionamentos:
ContaCorrente extends ContaBancaria
ContaPolpanca extends ContaBancaria
*/
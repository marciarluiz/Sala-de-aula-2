# UML — Sistema Bancário

Diagrama de classes (renderizado automaticamente pelo GitHub; também pode ser colado em https://mermaid.live ou redesenhado no draw.io).

Legenda: `+` público · `-` privado · `#` protegido · seta com triângulo vazado = herança (`extends`)

```mermaid
classDiagram
class ContaBancaria {
  -titular : String
  -saldo : double
  +ContaBancaria(titular : String, saldo : double)
  +getTitular() String
  +setTitular(titular : String) void
  +getSaldo() double
  #setSaldo(saldo : double) void
  +depositar(valor : double) void
  +sacar(valor : double) void
  +exibirSaldo() void
}
class ContaCorrente {
  -taxaSaque : double
  +ContaCorrente(titular : String, saldo : double, taxaSaque : double)
  +getTaxaSaque() double
  +setTaxaSaque(taxaSaque : double) void
  +sacar(valor : double) void
}
class ContaPoupanca {
  -taxaRendimento : double
  +ContaPoupanca(titular : String, saldo : double, taxaRendimento : double)
  +getTaxaRendimento() double
  +setTaxaRendimento(taxaRendimento : double) void
  +sacar(valor : double) void
  +aplicarRendimento() void
}
ContaBancaria <|-- ContaCorrente
ContaBancaria <|-- ContaPoupanca
```

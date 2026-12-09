# Diagrama UML — Atividade 12: Encapsulamento

O `saldo` de `ContaBancaria` é privado (`-`) e só muda pelos métodos públicos
`depositar()` e `sacar()`.

## Diagrama em Mermaid

```mermaid
classDiagram
    class ContaBancaria {
        -int numeroConta
        -String titular
        -double saldo
        +ContaBancaria(int numeroConta, String titular, double saldo)
        +int getNumeroConta()
        +String getTitular()
        +void setTitular(String titular)
        +double getSaldo()
        +void depositar(double valor)
        +void sacar(double valor)
        +void exibirSaldo()
    }
    class Cliente {
        -String nome
        -String cpf
        -ContaBancaria conta
        +Cliente(String nome, String cpf, ContaBancaria conta)
        +String getNome()
        +void setNome(String nome)
        +String getCpf()
        +ContaBancaria getConta()
        +void setConta(ContaBancaria conta)
        +void exibirDados()
    }
    class Transacao {
        -String tipo
        -double valor
        +Transacao(String tipo, double valor)
        +String getTipo()
        +void setTipo(String tipo)
        +double getValor()
        +void setValor(double valor)
        +void registrar(ContaBancaria conta)
    }
    Cliente "1" --> "1" ContaBancaria : possui
    Transacao --> ContaBancaria : registra em
```

## Código PlantUML

```plantuml
@startuml
class ContaBancaria {
  - numeroConta : int
  - titular : String
  - saldo : double
  + ContaBancaria(numeroConta : int, titular : String, saldo : double)
  + getNumeroConta() : int
  + getTitular() : String
  + setTitular(titular : String) : void
  + getSaldo() : double
  + depositar(valor : double) : void
  + sacar(valor : double) : void
  + exibirSaldo() : void
}

class Cliente {
  - nome : String
  - cpf : String
  - conta : ContaBancaria
  + Cliente(nome : String, cpf : String, conta : ContaBancaria)
  + getNome() : String
  + setNome(nome : String) : void
  + getCpf() : String
  + getConta() : ContaBancaria
  + setConta(conta : ContaBancaria) : void
  + exibirDados() : void
}

class Transacao {
  - tipo : String
  - valor : double
  + Transacao(tipo : String, valor : double)
  + getTipo() : String
  + setTipo(tipo : String) : void
  + getValor() : double
  + setValor(valor : double) : void
  + registrar(conta : ContaBancaria) : void
}

Cliente "1" --> "1" ContaBancaria : possui
Transacao --> ContaBancaria : registra em
@enduml
```

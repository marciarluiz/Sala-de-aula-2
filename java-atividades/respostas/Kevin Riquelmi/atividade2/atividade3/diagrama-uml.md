# Diagrama UML — Atividade 3: Sistema de Veículos

Diagrama de classes em Mermaid (pode ser aberto no diagrams.net / draw.io, no GitHub ou no Mermaid Live Editor). O mesmo diagrama está no arquivo `diagrama-uml.puml` em PlantUML.

```mermaid
classDiagram
    class Veiculo {
        -String marca
        -String modelo
        -int ano
        +Veiculo(String marca, String modelo, int ano)
        +ligar() void
        +exibirInformacoes() void
    }
    class Carro {
        -int numeroPortas
        +Carro(String marca, String modelo, int ano, int numeroPortas)
        +ligar() void
        +exibirInformacoes() void
    }
    class Moto {
        -int cilindradas
        +Moto(String marca, String modelo, int ano, int cilindradas)
        +ligar() void
        +exibirInformacoes() void
    }
    Carro --|> Veiculo
    Moto --|> Veiculo
```

Relacionamentos de herança: Carro, Moto herdam de Veiculo (extends).
Atributos privados (-), métodos públicos (+).

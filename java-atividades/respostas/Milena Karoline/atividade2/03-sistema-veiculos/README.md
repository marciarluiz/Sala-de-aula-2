# Atividade 03 — Sistema de Veículos

## Enunciado resumido

Superclasse `Veiculo` com marca, modelo e ano. Subclasses `Carro` (com número de portas, que liga com "Carro ligado!") e `Moto` (com cilindradas, que liga com "Moto ligada!"). O método `ligar()` é sobrescrito em cada subclasse e `exibirInformacoes()` mostra os dados do veículo. O `Main` cria 1 carro e 1 moto.

## Classes

- `Veiculo.java` — superclasse: marca, modelo e ano; liga o veículo e exibe as informações.
- `Carro.java` — subclasse de Veiculo: número de portas; liga com "Carro ligado!".
- `Moto.java` — subclasse de Veiculo: cilindradas; liga com "Moto ligada!".
- `Main.java` — cria os objetos com valores fixos e demonstra o comportamento das classes.

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
--- Carro ---
Marca: Toyota
Modelo: Corolla
Ano: 2023
Número de portas: 4
Carro ligado!

--- Moto ---
Marca: Honda
Modelo: CG 160
Ano: 2024
Cilindradas: 160
Moto ligada!
```

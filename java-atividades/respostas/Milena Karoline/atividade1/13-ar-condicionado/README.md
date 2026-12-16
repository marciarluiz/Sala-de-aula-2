# Atividade 13 — Ar-Condicionado

## Enunciado resumido

Criar uma classe `ArCondicionado` com marca, temperatura (16 a 30 graus) e estado (ligado/desligado), com os métodos ligar, desligar, aumentar temperatura e diminuir temperatura. As classes de apoio são `ControleRemoto` (comanda o aparelho) e `Ambiente` (o cômodo onde o aparelho está).

## Classes

- `ArCondicionado` — marca, temperatura, ligado; `ligar()`, `desligar()`, `aumentarTemperatura()`, `diminuirTemperatura()`, `mostrarEstado()`.
- `ControleRemoto` — modelo, arCondicionado; `ligar()`, `desligar()`, `aumentarTemperatura()`, `diminuirTemperatura()`.
- `Ambiente` — nome, arCondicionado; `mostrarAmbiente()`.
- `Main` — 1 aparelho LG (22 graus) no Quarto; ligar, aumentar a temperatura 2 vezes, diminuir 1 vez e desligar.

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
=== Ar-Condicionado ===
Ambiente: Quarto
Ar-condicionado LG - desligado, temperatura 22 graus
--- Ligando ---
Controle AC-01: ligando o ar-condicionado.
Ar-condicionado LG ligado.
--- Aumentando a temperatura ---
Controle AC-01: aumentando a temperatura.
Temperatura: 23 graus.
Controle AC-01: aumentando a temperatura.
Temperatura: 24 graus.
--- Diminuindo a temperatura ---
Controle AC-01: diminuindo a temperatura.
Temperatura: 23 graus.
--- Desligando ---
Controle AC-01: desligando o ar-condicionado.
Ar-condicionado LG desligado.
--- Estado final ---
Ambiente: Quarto
Ar-condicionado LG - desligado, temperatura 23 graus
```

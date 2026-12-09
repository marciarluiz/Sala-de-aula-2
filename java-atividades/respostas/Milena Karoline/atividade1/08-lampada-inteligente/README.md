# Atividade 08 — Lâmpada Inteligente

## Enunciado resumido

Criar uma classe `Lampada` com cor, potência e estado (ligada/desligada), com os métodos ligar, desligar e mostrar o estado. As classes de apoio são `Interruptor` (liga/desliga uma lâmpada) e `Comodo` (agrupa as lâmpadas de um cômodo).

## Classes

- `Lampada` — cor, potencia, ligada; `ligar()`, `desligar()`, `mostrarEstado()`.
- `Interruptor` — numero, lampada; `ligarLampada()`, `desligarLampada()`, `alternar()`.
- `Comodo` — nome, lista de lampadas; `adicionarLampada()`, `mostrarComodo()`.
- `Main` — cria 2 lâmpadas (uma ligada e outra desligada), 2 interruptores e um cômodo "Sala de estar".

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
=== Lampada Inteligente ===
Comodo: Sala de estar
Lampada branca (60W): ligada
Lampada amarela (40W): desligada
--- Usando os interruptores ---
Interruptor 2: ligando a lampada.
Lampada amarela ligada.
Interruptor 1: desligando a lampada.
Lampada branca desligada.
--- Estado final ---
Comodo: Sala de estar
Lampada branca (60W): desligada
Lampada amarela (40W): ligada
```

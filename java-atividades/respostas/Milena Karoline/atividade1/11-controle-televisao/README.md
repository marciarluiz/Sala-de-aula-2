# Atividade 11 — Controle de Televisão

## Enunciado resumido

Criar uma classe `Televisao` com marca, volume (0 a 100) e canal, com os métodos aumentar volume, diminuir volume e mudar de canal. As classes de apoio são `ControleRemoto` (comanda a TV) e `Canal` (número e nome do canal).

## Classes

- `Televisao` — marca, volume, canal; `aumentarVolume()`, `diminuirVolume()`, `mudarCanal(int)`, `mostrarEstado()`.
- `ControleRemoto` — modelo, televisao; `aumentarVolume()`, `diminuirVolume()`, `mudarCanal(int)`, `mudarCanal(Canal)`.
- `Canal` — numero, nome.
- `Main` — 1 TV Samsung (volume 20, canal 5); aumenta o volume 2 vezes, diminui 1 vez e muda de canal (7 e depois o canal 12 "Filmes").

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
=== Controle de Televisao ===
Televisao Samsung - volume 20, canal 5
--- Aumentando o volume ---
Controle RC-01: aumentando o volume.
Volume: 21
Controle RC-01: aumentando o volume.
Volume: 22
--- Diminuindo o volume ---
Controle RC-01: diminuindo o volume.
Volume: 21
--- Mudando de canal ---
Controle RC-01: mudando o canal.
Canal alterado para 7.
Controle RC-01: mudando para o canal Filmes.
Canal alterado para 12.
--- Estado final ---
Televisao Samsung - volume 21, canal 12
```

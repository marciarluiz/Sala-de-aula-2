# Atividade 09 — Sistema de Dispositivos

## Enunciado resumido

Superclasse `Dispositivo` com marca e estado ligado/desligado. Subclasses `Televisao` (com canal, que liga com "Televisão ligada no canal informado") e `Computador` (com sistema operacional, que liga com "Computador iniciando o sistema operacional"). Métodos `ligar()`, `desligar()` e `exibirEstado()`. O `Main` cria 1 televisão e 1 computador.

## Classes

- `Dispositivo.java` — superclasse: marca e estado ligado/desligado; liga, desliga e exibe o estado.
- `Televisao.java` — subclasse de Dispositivo: canal; liga com "Televisão ligada no canal informado".
- `Computador.java` — subclasse de Dispositivo: sistema operacional; liga iniciando o sistema operacional.
- `Main.java` — cria os objetos com valores fixos e demonstra o comportamento das classes.

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
Dispositivo ligado.
Televisão ligada no canal 5.
--- Estado ---
Marca: Samsung
Status: Ligado
Canal: 5
Dispositivo desligado.
--- Estado ---
Marca: Samsung
Status: Desligado
Canal: 5

Dispositivo ligado.
Computador iniciando o sistema operacional Windows 11.
--- Estado ---
Marca: Dell
Status: Ligado
Sistema operacional: Windows 11
Dispositivo desligado.
--- Estado ---
Marca: Dell
Status: Desligado
Sistema operacional: Windows 11
```

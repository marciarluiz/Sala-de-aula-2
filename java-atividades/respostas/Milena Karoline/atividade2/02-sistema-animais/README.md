# Atividade 02 — Sistema de Animais

## Enunciado resumido

Superclasse `Animal` com nome e idade. Subclasses `Cachorro` (com raça, que late "Au au!") e `Gato` (com cor, que mia "Miau!"). O método `emitirSom()` é sobrescrito em cada subclasse e `exibirDados()` mostra os dados do animal. O `Main` cria 1 cachorro e 1 gato.

## Classes

- `Animal.java` — superclasse: nome e idade; emite um som genérico e exibe os dados.
- `Cachorro.java` — subclasse de Animal: raça; late "Au au!".
- `Gato.java` — subclasse de Animal: cor; mia "Miau!".
- `Main.java` — cria os objetos com valores fixos e demonstra o comportamento das classes.

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
--- Cachorro ---
Nome: Rex
Idade: 3 anos
Raça: Labrador
Au au!

--- Gato ---
Nome: Mia
Idade: 2 anos
Cor: Branca
Miau!
```

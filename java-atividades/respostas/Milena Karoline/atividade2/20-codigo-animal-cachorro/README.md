# Atividade 20 — Código: Animal e Cachorro

**Resposta correta: b** — `Cachorro` herda de `Animal` e sobrescreve
`emitirSom`, exibindo "Au au!".

## Demonstração

O código usa exatamente o enunciado como base: `Animal` tem `emitirSom()`
imprimindo "Som de animal" e `Cachorro extends Animal` sobrescreve o método
com `@Override`, imprimindo "Au au!". O `Main` cria um `Cachorro` e chama
`emitirSom()`. `Dono` é apenas uma classe de apoio e não muda esse
comportamento.

## Como compilar e executar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
Au au!
Ana chamou o cachorro:
Au au!
```

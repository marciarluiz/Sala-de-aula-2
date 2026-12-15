# Atividade 14 — Polimorfismo

**Resposta correta: a** — Polimorfismo.

## Demonstração

`Animal` define `emitirSom()`. `Cachorro` e `Gato` sobrescrevem o método com
`@Override`: o cachorro diz "Au au!" e o gato diz "Miau!". No `Main`, as
variáveis são do tipo `Animal`, mas cada objeto executa a sua própria versão
do método.

## Como compilar e executar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
Rex faz: Au au!
Mimi faz: Miau!
Bicho faz: Som de animal
```

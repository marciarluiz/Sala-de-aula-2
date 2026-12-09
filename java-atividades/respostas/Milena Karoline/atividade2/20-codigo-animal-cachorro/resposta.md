# Atividade 20 — Código: Animal e Cachorro

## Enunciado resumido

Dado o código em que `Animal` tem o método `emitirSom()` imprimindo
"Som de animal" e `Cachorro extends Animal` sobrescreve `emitirSom()` com
`@Override` imprimindo "Au au!", o que acontece quando o `Main` cria um
`Cachorro` e chama `emitirSom()`?

## Alternativa correta

**b) `Cachorro` herda de `Animal` e sobrescreve `emitirSom`, exibindo "Au au!".**

## Justificativa

`Cachorro extends Animal`, então ele herda tudo de `Animal`, mas o método
`emitirSom()` foi sobrescrito (`@Override`) na subclasse. Quando o objeto é
um `Cachorro`, vale a versão da subclasse: o programa exibe "Au au!" e não
"Som de animal". É o polimorfismo por sobrescrita em ação.

## Por que as outras estão erradas

- **a)** O programa não exibe "Som de animal": essa é a versão da superclasse,
  que foi sobrescrita pelo cachorro.
- **c)** Não há erro de compilação: `extends` e `@Override` estão corretos e
  o método sobrescrito tem a mesma assinatura do original.
- **d)** `Cachorro` não é a superclasse de `Animal`: é o contrário — `Animal`
  é a superclasse e `Cachorro` é a subclasse.
- **e)** O método não é herdado sem alteração: ele foi sobrescrito, por isso
  o comportamento muda para "Au au!".

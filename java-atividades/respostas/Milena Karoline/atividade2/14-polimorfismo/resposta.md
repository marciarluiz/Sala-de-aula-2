# Atividade 14 — Polimorfismo

## Enunciado resumido

Qual conceito permite que um mesmo método (`emitirSom()`, por exemplo) tenha
comportamentos diferentes em classes diferentes (`Cachorro` e `Gato`)?

## Alternativa correta

**a) Polimorfismo.**

## Justificativa

Polimorfismo é quando o mesmo método assume várias formas: cada subclasse
sobrescreve o método da superclasse com o seu próprio comportamento. No
programa, `Cachorro` e `Gato` sobrescrevem `emitirSom()` de `Animal` com
`@Override`, então a mesma chamada produz "Au au!" para o cachorro e "Miau!"
para o gato.

## Por que as outras estão erradas

- **b)** Herança é herdar atributos e métodos, não é o fato de o mesmo método
  ter comportamentos diferentes.
- **c)** Encapsulamento protege os dados com atributos privados, não muda o
  comportamento de um método.
- **d)** Abstração mostra só o essencial de um objeto, não é a sobrescrita de
  um método.
- **e)** Classe é o modelo que define atributos e comportamentos, não o
  conceito de várias formas para o mesmo método.

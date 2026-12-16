# Atividade 20 — Código Java — Animal e Cachorro

Aluno: João Vitor Pereira Maciel

**Resposta: b) A classe Cachorro herda da classe Animal e sobrescreve o método emitirSom(), fazendo com que a mensagem "Au au!" seja exibida.**

A palavra extends faz Cachorro herdar de Animal, e o @Override indica que emitirSom() foi redefinido na subclasse. Como o objeto criado no main é um Cachorro, é a versão dele que roda, imprimindo "Au au!" em vez de "Som de animal".

# Atividade 18 — Multiplicidade

**Resposta correta: a** — multiplicidade 1 para 0..*.

## Demonstração

Um `Usuario` pode ter 0 ou vários `Emprestimo`s (0..*), e cada `Emprestimo`
pertence a um único `Usuario` (1). No `Main`, Ana tem dois empréstimos e
Bruno tem zero — os dois casos são válidos. A `Biblioteca` registra os
empréstimos.

## Como compilar e executar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
Usuario: Ana - Codigo: 1
Emprestimo 101: livro 'Dom Casmurro' - Usuario: Ana
Emprestimo 102: livro 'O Cortico' - Usuario: Ana
Biblioteca Biblioteca Central registrou o emprestimo 101 do livro 'Dom Casmurro'.
Biblioteca Biblioteca Central registrou o emprestimo 102 do livro 'O Cortico'.
Usuario: Bruno - Codigo: 2
Bruno nao possui emprestimos no momento.
```

# Atividade 07 — Sistema de Biblioteca

## Enunciado resumido

Superclasse `MaterialBiblioteca` com título e ano de publicação. Subclasses `Livro` (com autor, prazo de empréstimo de 14 dias) e `Revista` (com edição, prazo de empréstimo de 7 dias). O método `calcularPrazoEmprestimo()` retorna o prazo em dias e `exibirInformacoes()` mostra os dados do material. O `Main` cria 2 livros e 2 revistas.

## Classes

- `MaterialBiblioteca.java` — superclasse: título e ano de publicação; calcula o prazo de empréstimo e exibe as informações.
- `Livro.java` — subclasse de MaterialBiblioteca: autor; prazo de empréstimo de 14 dias.
- `Revista.java` — subclasse de MaterialBiblioteca: edição; prazo de empréstimo de 7 dias.
- `Main.java` — cria os objetos com valores fixos e demonstra o comportamento das classes.

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
--- Livro ---
Título: Dom Casmurro
Ano de publicação: 1899
Autor: Machado de Assis
Prazo de empréstimo: 14 dias

--- Livro ---
Título: O Pequeno Príncipe
Ano de publicação: 1943
Autor: Antoine de Saint-Exupéry
Prazo de empréstimo: 14 dias

--- Revista ---
Título: Ciência Hoje
Ano de publicação: 2024
Edição: 350
Prazo de empréstimo: 7 dias

--- Revista ---
Título: National Geographic
Ano de publicação: 2023
Edição: 120
Prazo de empréstimo: 7 dias
```

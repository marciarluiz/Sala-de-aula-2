# Atividade 09 — Cadastro de Livros

## Enunciado resumido

Criar uma classe `Livro` com título, autor e número de páginas, com os métodos abrir livro, fechar livro e mostrar detalhes. As classes de apoio são `Autor` (nome, nacionalidade) e `Editora` (nome, cidade); cada livro tem um autor e uma editora.

## Classes

- `Livro` — titulo, autor, editora, numeroPaginas, aberto; `abrirLivro()`, `fecharLivro()`, `mostrarDetalhes()`.
- `Autor` — nome, nacionalidade.
- `Editora` — nome, cidade.
- `Main` — cadastra 3 livros: "Dom Casmurro", "A Hora da Estrela" e "O Pequeno Principe".

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
=== Cadastro de Livros ===
Livro "Dom Casmurro" aberto.
Titulo: Dom Casmurro
Autor: Machado de Assis (brasileira)
Editora: Editora Globo - Sao Paulo
Numero de paginas: 256
Estado: aberto
---
Titulo: A Hora da Estrela
Autor: Clarice Lispector (brasileira)
Editora: Editora Rocco - Rio de Janeiro
Numero de paginas: 88
Estado: fechado
---
Livro "O Pequeno Principe" aberto.
Titulo: O Pequeno Principe
Autor: Antoine de Saint-Exupery (francesa)
Editora: Editora Globo - Sao Paulo
Numero de paginas: 96
Estado: aberto
Livro "O Pequeno Principe" fechado.
```

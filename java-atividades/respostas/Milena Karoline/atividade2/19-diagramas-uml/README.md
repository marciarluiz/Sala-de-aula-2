# Atividade 19 — Diagramas da UML

**Resposta correta: e** — casos de uso = funcionalidades e atores; classes =
classes e relacionamentos; sequência = interações ao longo do tempo.

## Demonstração

O exemplo usa o diagrama de classes: `Usuario`, `Pedido` e `Produto`, com
`Pedido` relacionado a um cliente e a um produto. Os outros diagramas citados
na resposta têm papéis diferentes: o de casos de uso mostra o que o sistema
faz para cada ator, e o de sequência mostra a ordem das interações no tempo.

## Como compilar e executar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
Usuario: Ana - E-mail: ana@email.com
Produto: Livro de Java - Preco: R$ 89.9
Pedido 1 - Cliente: Ana - Produto: Livro de Java - Total: R$ 89.9
```

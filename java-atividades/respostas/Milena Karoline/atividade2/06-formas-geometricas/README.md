# Atividade 06 — Formas Geométricas

## Enunciado resumido

Superclasse abstrata `FormaGeometrica` com o método abstrato `calcularArea()`. Subclasses `Circulo` (com raio, área = pi × raio²) e `Retangulo` (com base e altura, área = base × altura). O método `exibirResultado()` mostra os dados da forma e a área calculada. O `Main` cria 1 círculo e 1 retângulo.

## Classes

- `FormaGeometrica.java` — superclasse abstrata: método abstrato calcularArea() e exibirResultado().
- `Circulo.java` — subclasse de FormaGeometrica: raio; área = pi × raio².
- `Retangulo.java` — subclasse de FormaGeometrica: base e altura; área = base × altura.
- `Main.java` — cria os objetos com valores fixos e demonstra o comportamento das classes.

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
--- Círculo ---
Raio: 5.0
Área: 78.53981633974483

--- Retângulo ---
Base: 4.0
Altura: 6.0
Área: 24.0
```

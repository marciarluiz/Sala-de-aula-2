# Atividade 10 — Sistema de Transporte

## Enunciado resumido

Superclasse `Transporte` com modelo e capacidade de passageiros. Subclasses `Onibus` (com tarifa, que move com "Ônibus transportando passageiros") e `Bicicleta` (com tipo, que move com "Bicicleta em movimento"). O método `mover()` é sobrescrito em cada subclasse e `exibirInformacoes()` mostra os dados do transporte. O `Main` cria 2 ônibus e 2 bicicletas.

## Classes

- `Transporte.java` — superclasse: modelo e capacidade de passageiros; move o transporte e exibe as informações.
- `Onibus.java` — subclasse de Transporte: tarifa; move com "Ônibus transportando passageiros".
- `Bicicleta.java` — subclasse de Transporte: tipo; move com "Bicicleta em movimento".
- `Main.java` — cria os objetos com valores fixos e demonstra o comportamento das classes.

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
--- Ônibus ---
Modelo: Mercedes-Benz OF-1721
Capacidade de passageiros: 45
Tarifa: R$ 4.5
Ônibus transportando passageiros.

--- Ônibus ---
Modelo: Volvo B8R
Capacidade de passageiros: 50
Tarifa: R$ 5.0
Ônibus transportando passageiros.

--- Bicicleta ---
Modelo: Caloi 10
Capacidade de passageiros: 1
Tipo: Urbana
Bicicleta em movimento.

--- Bicicleta ---
Modelo: Trek Marlin
Capacidade de passageiros: 1
Tipo: Esportiva
Bicicleta em movimento.
```

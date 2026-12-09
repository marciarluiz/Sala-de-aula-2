# Atividade 03 - Cadastro de Veiculos

## Enunciado resumido
Criar uma classe `Carro` com os atributos `modelo`, `marca`, `ano` e `ligado`,
e os metodos `ligar`, `desligar` e `exibirInformacoes`. O carro nao pode ser
ligado duas vezes sem ser desligado. Classes de apoio: `Motor` (motor do carro)
e `Motorista` (quem dirige o carro).

## Classes
- `Carro` - modelo, marca, ano, ligado; ligar, desligar, exibirInformacoes
- `Motor` - tipo, potencia, carro; exibirDados
- `Motorista` - nome, cnh, carro; exibirDados
- `Main` - cadastra e testa 2 carros (inclui tentar ligar duas vezes)

## Como compilar e rodar
```bash
cd src
javac *.java
java Main
```

## Saida esperada
```
Modelo: Uno
Marca: Fiat
Ano: 2015
Ligado: Nao
Uno ligado.
Uno ja esta ligado.
Uno desligado.
Modelo: Uno
Marca: Fiat
Ano: 2015
Ligado: Nao
Modelo: Gol
Marca: Volkswagen
Ano: 2020
Ligado: Nao
Gol ligado.
Modelo: Gol
Marca: Volkswagen
Ano: 2020
Ligado: Sim
Tipo: Flex
Potencia: 75 cv
Carro: Uno
Nome: Joao Silva
CNH: 123456789
Carro: Uno
```

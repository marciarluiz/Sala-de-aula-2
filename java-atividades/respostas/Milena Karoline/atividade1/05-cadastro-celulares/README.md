# Atividade 05 - Cadastro de Celulares

## Enunciado resumido
Criar uma classe `Celular` com os atributos `marca`, `modelo` e `bateria`,
e os metodos `ligar`, `exibirInformacoes` e `carregarBateria`. Classes de apoio:
`Bateria` (bateria do celular) e `Carregador` (carrega o celular).

## Classes
- `Celular` - marca, modelo, bateria; ligar, exibirInformacoes, carregarBateria
- `Bateria` - capacidade, nivel; carregar, exibirDados
- `Carregador` - marca, potencia; carregarCelular, exibirDados
- `Main` - cadastra e testa 2 celulares

## Como compilar e rodar
```bash
cd src
javac *.java
java Main
```

## Saida esperada
```
Marca: Samsung
Modelo: Galaxy S23
Bateria: 50%
Galaxy S23 ligado.
Carregando celular com carregador Samsung...
Bateria carregada. Nivel atual: 70%
Marca: Samsung
Modelo: Galaxy S23
Bateria: 70%
Marca: Apple
Modelo: iPhone 14
Bateria: 30%
iPhone 14 ligado.
Bateria carregada. Nivel atual: 80%
Marca: Apple
Modelo: iPhone 14
Bateria: 80%
```

# Atividade 06 - Cadastro de Animais

## Enunciado resumido
Criar uma classe `Cachorro` com os atributos `nome`, `raca` e `idade`,
e os metodos `latir`, `brincar` e `exibirDados`. Classes de apoio: `Dono`
(dono do cachorro) e `Brinquedo` (brinquedo do cachorro).

## Classes
- `Cachorro` - nome, raca, idade; latir, brincar, exibirDados
- `Dono` - nome, telefone, cachorro; exibirDados
- `Brinquedo` - nome, tipo, cachorro; exibirDados
- `Main` - cadastra e exibe 3 cachorros

## Como compilar e rodar
```bash
cd src
javac *.java
java Main
```

## Saida esperada
```
Nome: Rex
Raca: Pastor Alemao
Idade: 5 anos
Rex: Au au!
Rex esta brincando.
Nome: Luna
Raca: Poodle
Idade: 3 anos
Luna: Au au!
Luna esta brincando.
Nome: Thor
Raca: Labrador
Idade: 2 anos
Thor: Au au!
Thor esta brincando.
Nome: Carlos Souza
Telefone: (83) 99999-0000
Cachorro: Rex
Nome: Bolinha
Tipo: Bola
Cachorro: Rex
```

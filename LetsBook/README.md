# Let's Book

Loja online de livros do gênero suspense, feita em Java como projeto de estudo de Programação Orientada a Objetos.

## Sobre o projeto

Este é o início do projeto. Por enquanto, ele funciona como uma **vitrine** com uma **simulação de compra**: mostra os livros da loja e calcula o valor que cada pessoa pagaria por cada um.

## O que é mostrado

Para cada livro, o sistema exibe:

- título
- autor
- quantidade de páginas
- valor
- valor total, seguindo as regras abaixo

## Regras da loja

- **Desconto:** livros com valor a partir de R$ 60,00 ganham 10% de desconto, calculado automaticamente no valor total.
- **Frete:** todos os livros físicos (capa dura e capa normal) têm taxa de frete de R$ 20,00, somada ao valor total.
- **E-book:** não tem frete. A pessoa recebe a instrução de que o e-book será enviado para o e-mail cadastrado.
- **Brinde:** na primeira compra, todos os clientes ganham um livro de brinde, e na compra de um livro de capa dura, é adicionado um brinde surpresa.

## Conceitos de POO usados

- **Classes e objetos:** um molde de livro e os livros criados a partir dele.
- **Construtor:** cada livro já nasce com título, autor, páginas e valor.
- **Encapsulamento:** o valor é privado e só muda por um método com regra (precisa ser maior que zero).
- **Herança:** a classe `Livro` é a mãe, e `CapaDura`, `CapaNormal` e `Ebook` são as filhas.
- **Polimorfismo:** cada tipo de livro mostra as informações do seu jeito, e as capas calculam o valor final somando o frete.

## Estrutura do projeto

- `Livro.java`: classe mãe
- `CapaDura.java`: livro de capa dura
- `CapaNormal.java`: livro de capa normal
- `Ebook.java`: livro digital
- `Principal.java`: cria os livros e exibe a vitrine

## Próximos passos

O projeto vai evoluir conforme eu for aprendendo novos conteúdos e conceitos.

Algumas ideias para as próximas versões:

- Carrinho de compras, onde a pessoa escolhe vários livros e o sistema soma o total (usando `ArrayList`).
- Transformar a classe `Livro` em classe abstrata.
- Guardar os livros em um banco de dados, integrando Java com MySQL.

## Como executar

Compile os arquivos `.java` da pasta e execute a classe `Principal`.
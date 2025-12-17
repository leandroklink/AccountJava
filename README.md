# Estudo da classe Account – Java

Este projeto faz parte dos meus estudos em Java utilizando o livro **Java Como Programar**.

## Descrição

Neste exemplo é apresentada a classe `Account`, que representa uma conta bancária e é responsável por manter o saldo associado a ela.

A classe possui uma variável de instância chamada `balance`, do tipo `double`, que armazena o saldo da conta. Essa variável é declarada no corpo da classe, fora dos métodos, fazendo com que cada objeto `Account` tenha sua própria cópia do saldo, de forma independente.

## Construtor

O construtor da classe recebe um valor inicial (`initialBalance`) que representa o saldo inicial da conta. Antes de atribuir esse valor à variável `balance`, é realizada uma validação para garantir que o valor seja maior que zero. Caso contrário, o saldo permanece com o valor padrão `0.0`.

## Métodos

- **credit(double amount)**  
  Adiciona um valor ao saldo atual da conta. Esse método não retorna nenhum valor, pois sua função é apenas atualizar o estado do objeto.

- **getBalance()**  
  Retorna o valor atual do saldo da conta, permitindo que outras classes acessem essa informação.

## Conceitos abordados

- Classes e objetos  
- Variáveis de instância  
- Construtores  
- Encapsulamento básico  
- Métodos com e sem retorno  

Este exemplo reforça o conceito de variáveis de instância, mostrando que elas podem ser utilizadas por todos os métodos da classe, pois fazem parte do estado do objeto.

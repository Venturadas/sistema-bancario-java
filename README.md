# Sistema Bancário em Java (Console)

Programa de terminal feito em Java para praticar os fundamentos da linguagem: um menu interativo para controlar saldo, depósitos e saques.

## Funcionalidades

- Ver saldo
- Depositar (aceita apenas valores acima de R$ 0,50)
- Sacar (valida valor negativo, zero e saldo insuficiente)
- Histórico de depósitos
- Histórico de saques
- Encerrar digitando `SAIR` (aceita maiúsculas ou minúsculas)

## Conceitos praticados

- Métodos (`static`, parâmetros, `void`)
- Variáveis `private` e encapsulamento
- `ArrayList<Double>`
- Entrada de dados com `Scanner`
- Estruturas `while`, `if / else if / else` e `for-each`
- Manipulação de `String` (`equals`, `toUpperCase`)

## Como executar

Requisito: JDK 17 ou superior.

```bash
git clone https://github.com/SEU-USUARIO/sistema-bancario-java.git
cd sistema-bancario-java
javac src/Main.java
java -cp src Main
```

> Dica: no Windows/Linux em português, digite decimais com **vírgula** (ex.: `40,50`).

## Exemplo de uso

```
            ==== MENU ====
 ===== 1 - VER MEU SALDO ===========
 ===== 2 - ADICIONAR SALDO =========
 ...
 ESCOLHA: 2
VALOR PARA DEPOSITO: 100
Valor de R$ 100.0 adicionado.
```

## Próximos passos

- Separar em classes (`Conta`, `Main`)
- Trocar `double` por `BigDecimal`
- Salvar os dados em arquivo ou banco de dados

## Autor

Richard Samia Ventura, estudante de Análise e Desenvolvimento de Sistemas (UNIMES).

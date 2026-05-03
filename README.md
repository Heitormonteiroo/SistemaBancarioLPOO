# Sistema Bancário — Orientação a Objetos em Java

Projeto desenvolvido em Java para a disciplina de Linguagem de Programação Orientada a Objetos (LPOO). Simula um sistema bancário com três tipos de conta, aplicando os principais conceitos de POO.

## Estrutura do projeto

```
src/Classes/
├── Conta.java             # Classe abstrata base
├── ContaCorrente.java     # Conta com operações padrão
├── ContaPoupanca.java     # Conta com rendimento simples
├── ContaInvestimento.java # Conta com investimento e tributação
├── Cliente.java           # Entidade titular da conta
├── Transacao.java         # Interface com operações bancárias
├── Tributavel.java        # Interface para contas com tributo
└── Teste.java             # Classe principal com casos de teste
```

## Funcionalidades

**Operações disponíveis em todas as contas**
- Depósito
- Saque
- Transferência entre contas
- Exibição de saldo

**Conta Corrente**
- Operações padrão sem taxas adicionais

**Conta Poupança**
- Operações padrão com rendimento configurável

**Conta Investimento**
- Alocação de parte do saldo em investimento
- Rendimento mensal de 1,2% sobre o valor investido
- Taxa de 1% sobre saques que utilizam o valor investido
- Cálculo automático de tributo proporcional em transferências

## Conceitos de POO aplicados

| Conceito             | Aplicação no projeto                                              |
|----------------------|-------------------------------------------------------------------|
| Herança              | `ContaCorrente`, `ContaPoupanca`, `ContaInvestimento` herdam de `Conta` |
| Classe abstrata      | `Conta` define o contrato base com métodos abstratos              |
| Interfaces           | `Transacao` (operações) e `Tributavel` (cálculo de imposto)       |
| Polimorfismo         | Contas tratadas pelo tipo `Conta` com comportamentos distintos    |
| Encapsulamento       | Atributos privados com getters/setters                            |

## Como executar

1. Abra o projeto em uma IDE Java (Eclipse, IntelliJ ou VS Code com extensão Java)
2. Execute a classe `Teste.java`

Ou via terminal:

```bash
javac src/Classes/*.java
java -cp src Classes.Teste
```

## Exemplo de uso

```java
Cliente cliente = new Cliente("Heitor");
ContaInvestimento conta = new ContaInvestimento(cliente);

conta.depositar(1000.00);
conta.Investir(500.00);
conta.render(3);         // rendimento de 3 meses
conta.sacar(200.00);     // aplica tributo se usar valor investido

System.out.println(conta);
```

## Autor

Heitor Monteiro Padovese  
Disciplina: Linguagem de Programação Orientada a Objetos (LPOO)

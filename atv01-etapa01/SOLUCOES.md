# Soluções - Exercícios de Padrões e Refatoração

## Resumo Geral

Este conjunto de exercícios implementa soluções refatoradas para problemas de design de software, aplicando **princípios SOLID** e **padrões de design** estudados na disciplina.

---

## Questão 11: Polimorfismo e Interface ✓

**Padrão**: Polimorfismo com Interface  
**Princípio SOLID**: Open/Closed, Liskov Substitution

### O que foi feito

- Criada interface `Pessoa` com contrato comum
- Implementações: `Chefe`, `Funcionario`, `Estagiario`
- Refatoração de `PagadorDeFuncionario`: 3 métodos → 1 método genérico
- Eliminação completa de duplicação de código

### Arquivos

```
q11/
├── Pessoa.java (interface)
├── Chefe.java
├── Funcionario.java
├── Estagiario.java
├── Conta.java
├── PagadorDeFuncionario.java (refatorado)
└── README.md
```

---

## Questão 12: Composição vs Herança ✓

**Padrão**: Strategy Pattern  
**Princípio SOLID**: Liskov Substitution, Single Responsibility

### O que foi feito

- Identificado e analisado problema com herança (violação LSP)
- Refatoração: substituição de herança por composição
- Estratégias de encargos: `EstrategiaDeEncargos`
- Implementações: `EncargosMovimentacaoPadrao`, `EncargosPagamento`, `EncargosDeposito`
- Remoção de exceções inesperadas

### Arquivos

```
q12/
├── EstrategiaDeEncargos.java (interface)
├── EncargosMovimentacaoPadrao.java
├── EncargosPagamento.java
├── EncargosDeposito.java
├── Movimentacao.java (refatorada)
├── Pagamento.java (refatorada)
├── Deposito.java (refatorada)
├── Conta.java
├── AnaliseProblematicoOriginal.java
└── README.md
```

---

## Questão 13: Strategy Pattern de Investimentos ✓

**Padrão**: Strategy Pattern  
**Princípio SOLID**: Open/Closed, Single Responsibility

### O que foi feito

- Implementado padrão Strategy para diferentes estratégias de investimento
- Interface: `EstrategiaDeInvestimento`
- Estratégias: `InvestimentoConservador`, `InvestimentoModerado`, `InvestimentoArrojado`
- Classe orquestradora: `RealizadorDeInvestimentos`
- Aplicação da regra: 75% do lucro (25% imposto)
- Uso de `Random` para simular probabilidades

### Arquivos

```
q13/
├── EstrategiaDeInvestimento.java (interface)
├── InvestimentoConservador.java
├── InvestimentoModerado.java
├── InvestimentoArrojado.java
├── RealizadorDeInvestimentos.java
├── Conta.java
├── ExemploInvestimentos.java
└── README.md
```

### Retornos

| Tipo        | Retorno                        |
| ----------- | ------------------------------ |
| Conservador | 0.8% (fixo)                    |
| Moderado    | 50% de 2.5% ou 50% de 0.7%     |
| Arrojado    | 20% de 5%, 30% de 3%, 50% 0.6% |

---

## Questão 14: Chain of Responsibility ✓

**Padrão**: Chain of Responsibility  
**Princípio SOLID**: Single Responsibility, Open/Closed

### O que foi feito

- Implementado padrão Chain of Responsibility para processar pedidos
- Interface: `Handler`
- Handlers implementados:
  1. `VerificacaoEstoqueHandler`
  2. `CalculoDescontoHandler`
  3. `ProcessamentoPagamentoHandler`
  4. `EnvioHandler`
- Política de descontos progressivos
- Classe orquestradora: `SistemaDeProcessamentoDePedidos`

### Arquivos

```
q14/
├── Handler.java (interface)
├── HandlerAbstrato.java
├── Pedido.java
├── VerificacaoEstoqueHandler.java
├── CalculoDescontoHandler.java
├── ProcessamentoPagamentoHandler.java
├── EnvioHandler.java
├── Estoque.java
├── PoliticaDeDesconto.java
├── ProcessadorDePagamento.java
├── GerenciadorDeEnvio.java
├── SistemaDeProcessamentoDePedidos.java
└── README.md
```

### Fluxo

```
Pedido → Verificação Estoque → Cálculo Desconto → Pagamento → Envio
```

---

## Padrões Utilizados

| Questão | Padrão                   | Tipo       |
| ------- | ------------------------ | ---------- |
| Q11     | Polimorfismo + Interface | Estrutural |
| Q12     | Strategy                 | Behavioral |
| Q13     | Strategy                 | Behavioral |
| Q14     | Chain of Responsibility  | Behavioral |

---

## Princípios SOLID Aplicados

### S - Single Responsibility

✓ Cada classe tem uma única responsabilidade bem definida

### O - Open/Closed

✓ Aberto para extensão, fechado para modificação
✓ Q11: Novos tipos de Pessoa sem modificar PagadorDeFuncionario
✓ Q13: Novos investimentos sem modificar RealizadorDeInvestimentos
✓ Q14: Novos handlers sem modificar SistemaDeProcessamento

### L - Liskov Substitution

✓ Subclasses substituem superclasses sem quebrar código
✓ Q12: Solução elimina violações desta regra

### I - Interface Segregation

✓ Interfaces pequenas e focadas
✓ Cada interface define exatamente o que precisa

### D - Dependency Inversion

✓ Código depende de abstrações, não de concretizações
✓ Uso de interfaces para injeção de dependências

---

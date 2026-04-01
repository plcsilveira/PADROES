# Questão 11 - Refatoração com Polimorfismo e Interface

## Problema Original

A classe `PagadorDeFuncionario` tinha 3 métodos praticamente idênticos:

- `pagaChefe()`
- `pagaFuncionario()`
- `pagaEstagiario()`

Cada um seguia o mesmo padrão: obter valor base + extras e depositar na conta. Isso violava o princípio **DRY** (Don't Repeat Yourself).

## Solução Implementada

### Princípios SOLID Aplicados

- **S**ingle Responsibility: Cada classe tem uma responsabilidade
- **O**pen/Closed: Sistema aberto para extensão (novos tipos de pessoa), fechado para modificação
- **L**iskov Substitution: Todas as classes implementam o mesmo contrato
- **I**nterface Segregation: Interface clara e coesa

### Estrutura

```
├── Pessoa (interface)
│   ├── getValorBase()
│   ├── getExtras()
│   └── depositaNaConta(double)
├── Chefe
├── Funcionario
├── Estagiario
├── Conta
└── PagadorDeFuncionario
    └── pagar(Pessoa pessoa)
```

### Benefícios

- ✓ Elimina duplicação de código
- ✓ Um único método `pagar()` funciona com qualquer tipo de Pessoa
- ✓ Fácil adicionar novos tipos sem modificar PagadorDeFuncionario
- ✓ Segue SOLID (Open/Closed Principle)
- ✓ Polimorfismo em ação

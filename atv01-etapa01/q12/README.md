# Questão 12 - Refatoração de Herança para Composição

## Problema Original

```java
public class Deposito extends Movimentacao {
    public double getEncargos() {
        throw new RuntimeException("Depositos não sofrem encargos");
    }
}
```

### Problemas Identificados

1. **Violação do Princípio de Substituição de Liskov (LSP)**
   - Uma subclasse não deveria alterar o contrato definido pela superclasse
   - O método `getEncargos()` tira funcionalidade ao invés de estender

2. **Fragilidade**
   - Código que funciona com `Movimentacao` pode quebrar com `Deposito`
   - Exceções não documentadas e inesperadas

3. **Dificuldade de Manutenção**
   - Adicionar novo tipo de movimentação requer nova herança
   - Difícil reutilizar diferentes estratégias de encargos

## Solução: Composição com Strategy Pattern

### Padrão Strategy para Encargos

```
EstrategiaDeEncargos (interface)
├── EncargosMovimentacaoPadrao (1%)
├── EncargosPagamento (1.5%)
└── EncargosDeposito (0%)
```

### Estrutura de Composição

```
Movimentacao
├── valor
├── conta
├── data
└── estrategiaEncargos: EstrategiaDeEncargos

Pagamento
├── (idem Movimentacao)
├── favorecido
├── formaDePagamento
└── estrategiaEncargos: EncargosPagamento

Deposito
├── (idem Movimentacao)
├── numeroEnvelope
└── estrategiaEncargos: EncargosDeposito
```

### Benefícios

- ✓ Sem violação de LSP
- ✓ Comportamento previsível e seguro
- ✓ Fácil mudar estratégia dinamicamente (setter)
- ✓ Reutilização de estratégias entre diferentes classes
- ✓ Sem exceções inesperadas
- ✓ Segue SOLID (Strategy Pattern)

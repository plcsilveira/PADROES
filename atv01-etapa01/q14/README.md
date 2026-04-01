# Questão 14 - Processamento de Pedidos com Chain of Responsibility

## Requisitos

Implementar um sistema de processamento de pedidos online com 4 etapas:

1. **Verificação de Estoque**
2. **Cálculo de Descontos**
3. **Processamento de Pagamento**
4. **Envio do Pedido**

## Padrão: Chain of Responsibility

Cada etapa é um "handler" que processa sua parte e passa para o próximo.

### Estrutura

```
Handler (interface)
├── processar(Pedido): boolean
└── setProximo(Handler): void

HandlerAbstrato (classe abstrata)
├── VerificacaoEstoqueHandler
├── CalculoDescontoHandler
├── ProcessamentoPagamentoHandler
└── EnvioHandler
```

### Fluxo de Processamento

```
Pedido
    ↓
[1] VerificacaoEstoqueHandler
    - Verifica se há estoque
    - Se SIM → passa para [2]
    - Se NÃO → para aqui
    ↓
[2] CalculoDescontoHandler
    - Calcula desconto progressivo
    - Sempre passa para [3]
    ↓
[3] ProcessamentoPagamentoHandler
    - Processa pagamento
    - Se SUCESSO → passa para [4]
    - Se FALHA → para aqui
    ↓
[4] EnvioHandler
    - Agenda envio
    - Gera código de rastreamento
    - Fim da cadeia
```

### Política de Desconto

```java
Valor < R$ 200.00   → Sem desconto
R$ 200 - R$ 499     → 5% desconto
R$ 500 - R$ 999     → 10% desconto
≥ R$ 1000           → 15% desconto
```

### Exemplos de Saída

```
TESTE 1: Pedido com estoque disponível
>>> [1] Processando: Verificação de Estoque
>>> [2] Processando: Cálculo de Desconto
>>> [3] Processando: Processamento de Pagamento
>>> [4] Processando: Envio do Pedido

TESTE 3: Pedido com estoque insuficiente
>>> [1] Processando: Verificação de Estoque
    ✗ Estoque insuficiente
    [Processo interrompe aqui]
```

## Benefícios

✓ **Separação de Responsabilidades**: Cada handler foca em uma etapa
✓ **Flexibilidade**: Fácil adicionar/remover/reordenar etapas
✓ **Extensibilidade**: Novos handlers sem modificar os existentes
✓ **Testabilidade**: Cada handler pode ser testado independentemente
✓ **Chain of Responsibility Pattern**: Implementação textbook

## Casos de Uso

- ✓ Processamento de pedidos
- ✓ Validação de formulários em múltiplas etapas
- ✓ Logging e auditoria em cadeia
- ✓ Workflows com múltiplas aprovações
- ✓ Processamento de requisições HTTP com middleware

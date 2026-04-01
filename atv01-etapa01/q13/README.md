# Questão 13 - Sistema de Investimentos com Strategy Pattern

## Requisitos

Implementar um sistema de investimentos onde:

- O titular recebe 75% do lucro (25% é imposto)
- Existem 3 tipos de investimento com diferentes retornos

## Tipos de Investimento

### 1. Conservador

- Retorno fixo: **0.8%**
- Previsível e seguro

### 2. Moderado

- 50% de chances: **2.5%**
- 50% de chances: **0.7%**
- Equilíbrio entre risco e retorno

### 3. Arrojado

- 20% de chances: **5.0%**
- 30% de chances: **3.0%**
- 50% de chances: **0.6%**
- Maior potencial, maior risco

## Solução: Strategy Pattern

### Padrão Strategy

```
EstrategiaDeInvestimento (interface)
├── InvestimentoConservador
├── InvestimentoModerado
└── InvestimentoArrojado
```

### Fluxo de Investimento

```
RealizadorDeInvestimentos
    ↓
    1. Recebe estratégia
    2. Calcula retorno (estratégia específica)
    3. Aplica regra: 75% do lucro (25% imposto)
    4. Adiciona ao saldo da conta
```

### Utilização

```java
Conta conta = new Conta("12345", 1000.0);

// Escolher estratégia
EstrategiaDeInvestimento estrategia = new InvestimentoConservador();

// Criar realizador com estratégia
RealizadorDeInvestimentos investidor = new RealizadorDeInvestimentos(estrategia);

// Executar investimento
investidor.investir(conta);

// Mudar para outra estratégia
investidor.setEstrategia(new InvestimentoArrojado());
investidor.investir(conta);
```

### Benefícios

- ✓ Fácil adicionar novos tipos de investimento
- ✓ Estratégias intercambiáveis em tempo de execução
- ✓ Código limpo e testável
- ✓ Segue Strategy Pattern e SOLID

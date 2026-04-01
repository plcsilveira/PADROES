/**
 * RealizadorDeInvestimentos implementa o padrão Strategy
 * 
 * Responsabilidades:
 * - Receber uma estratégia de investimento
 * - Aplicar a estratégia sobre o saldo da conta
 * - Calcular 75% do lucro (25% é imposto)
 * - Adicionar o resultado ao saldo da conta
 */
public class RealizadorDeInvestimentos {
    
    private EstrategiaDeInvestimento estrategia;
    
    public RealizadorDeInvestimentos(EstrategiaDeInvestimento estrategia) {
        this.estrategia = estrategia;
    }
    
    /**
     * Executa o investimento sobre a conta
     * @param conta a conta a investir
     */
    public void investir(Conta conta) {
        double saldoAtual = conta.getSaldo();
        
        // Calcula o retorno usando a estratégia
        double retornoBruto = estrategia.calcularRetorno(saldoAtual);
        
        // Aplicar a regra: apenas 75% do retorno (25% é imposto)
        double retornoLiquido = retornoBruto * 0.75;
        
        // Adiciona o retorno líquido ao saldo
        conta.adicionarAoSaldo(retornoLiquido);
        
        System.out.printf("Investimento realizado:\n");
        System.out.printf("  Saldo inicial: R$ %.2f\n", saldoAtual);
        System.out.printf("  Estratégia: %s\n", estrategia.toString());
        System.out.printf("  Retorno bruto: R$ %.2f\n", retornoBruto);
        System.out.printf("  Imposto (25%%): R$ %.2f\n", retornoBruto * 0.25);
        System.out.printf("  Retorno líquido (75%%): R$ %.2f\n", retornoLiquido);
        System.out.printf("  Novo saldo: R$ %.2f\n", conta.getSaldo());
    }
    
    /**
     * Define uma nova estratégia de investimento
     */
    public void setEstrategia(EstrategiaDeInvestimento estrategia) {
        this.estrategia = estrategia;
    }
    
    public EstrategiaDeInvestimento getEstrategia() {
        return estrategia;
    }
}

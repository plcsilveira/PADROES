/**
 * Exemplo de Uso: Sistema de Investimentos
 */
public class ExemploInvestimentos {
    
    public static void main(String[] args) {
        // Criar uma conta
        Conta conta = new Conta("12345", 1000.0);
        System.out.println("=== SISTEMA DE INVESTIMENTOS ===\n");
        System.out.printf("Saldo inicial da conta: R$ %.2f\n\n", conta.getSaldo());
        
        // Teste 1: Investimento Conservador
        System.out.println("--- Teste 1: Investimento Conservador ---");
        RealizadorDeInvestimentos investidor1 = new RealizadorDeInvestimentos(
            new InvestimentoConservador()
        );
        investidor1.investir(conta);
        
        System.out.println();
        
        // Teste 2: Investimento Moderado
        System.out.println("--- Teste 2: Investimento Moderado ---");
        RealizadorDeInvestimentos investidor2 = new RealizadorDeInvestimentos(
            new InvestimentoModerado()
        );
        investidor2.investir(conta);
        
        System.out.println();
        
        // Teste 3: Investimento Arrojado
        System.out.println("--- Teste 3: Investimento Arrojado ---");
        RealizadorDeInvestimentos investidor3 = new RealizadorDeInvestimentos(
            new InvestimentoArrojado()
        );
        investidor3.investir(conta);
        
        System.out.println();
        System.out.printf("Saldo final: R$ %.2f\n", conta.getSaldo());
    }
}

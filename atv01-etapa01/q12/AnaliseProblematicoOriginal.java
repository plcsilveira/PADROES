import java.util.Calendar;

/**
 * ANÁLISE DO PROBLEMA ORIGINAL:
 * 
 * 1. VIOLAÇÃO DO PRINCÍPIO DE SUBSTITUIÇÃO DE LISKOV (LSP)
 *    - Código cliente pode quebrar ao usar Deposito em vez de Movimentacao
 *    - getEncargos() não se comporta conforme o contrato esperado
 * 
 * 2. FRAGILIDADE
 *    - Não é seguro substituir Movimentacao por Deposito
 *    - Exceções não documentadas e inesperadas
 * 
 * 3. DIFICULDADE DE MANUTENÇÃO
 *    - Adicionar novo tipo de movimentação requer nova herança
 *    - Não é fácil reutilizar diferentes estratégias de encargos
 * 
 * SOLUÇÃO COM COMPOSIÇÃO E STRATEGY:
 * - Cada classe tem sua própria estratégia de encargos
 * - Não há violação de LSP
 * - Alterar estratégia é trivial (setter)
 * - Código cliente é seguro e previsível
 * - Segue de forma melhor o SOLID
 */

public class AnaliseProblematicoOriginal {
    
    /**
     * Exemplo de código que quebrava com a abordagem original
     */
    public static void processarMovimentacao(Movimentacao mov) {
        double encargos = mov.getEncargos(); // Lançava exceção se fosse Deposito
        System.out.println("Encargos: " + encargos);
    }
    
    /**
     * Com a nova abordagem, isso funciona de forma segura
     */
    public static void demonstracao() {
        Calendar hoje = Calendar.getInstance();
        Conta conta = new Conta("12345", 1000.0);
        
        // Movimentação padrão - 1% de encargos
        Movimentacao mov = new Movimentacao(100, conta, hoje, new EncargosMovimentacaoPadrao());
        System.out.println("Movimentação padrão - encargos: " + mov.getEncargos()); // 1.0
        
        // Pagamento - 1.5% de encargos
        Pagamento pag = new Pagamento(100, conta, hoje, "João", "Transferência");
        System.out.println("Pagamento - encargos: " + pag.getEncargos()); // 1.5
        
        // Depósito - sem encargos
        Deposito dep = new Deposito(100, conta, hoje, "ENV001");
        System.out.println("Depósito - encargos: " + dep.getEncargos()); // 0.0
    }
}

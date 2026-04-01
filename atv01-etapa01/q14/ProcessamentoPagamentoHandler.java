/**
 * Handler 3: Processa o pagamento
 */
public class ProcessamentoPagamentoHandler extends HandlerAbstrato {
    
    private ProcessadorDePagamento processador;
    
    public ProcessamentoPagamentoHandler(ProcessadorDePagamento processador) {
        this.processador = processador;
    }
    
    @Override
    public boolean processar(Pedido pedido) {
        System.out.println("\n>>> [3] Processando: Processamento de Pagamento");
        
        double valor = pedido.getValorFinal();
        System.out.printf("    Processando pagamento de R$ %.2f\n", valor);
        
        if (processador.processar(valor)) {
            System.out.println("    ✓ Pagamento processado com sucesso!");
            pedido.setStatusPagamento("APROVADO");
            
            // Passa para o próximo handler
            passarProximo(pedido);
            return true;
        } else {
            System.out.println("    ✗ Falha no processamento de pagamento");
            pedido.setStatusPagamento("RECUSADO");
            return false;
        }
    }
}

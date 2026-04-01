/**
 * Handler 1: Verifica a disponibilidade de estoque
 */
public class VerificacaoEstoqueHandler extends HandlerAbstrato {
    
    private Estoque estoque;
    
    public VerificacaoEstoqueHandler(Estoque estoque) {
        this.estoque = estoque;
    }
    
    @Override
    public boolean processar(Pedido pedido) {
        System.out.println("\n>>> [1] Processando: Verificação de Estoque");
        System.out.println("    Verificando disponibilidade do produto: " + pedido.getProdutoId());
        
        if (estoque.temEstoque(pedido.getProdutoId(), pedido.getQuantidade())) {
            System.out.println("    ✓ Estoque disponível!");
            pedido.setStatusEstoque("DISPONÍVEL");
            
            // Passa para o próximo handler
            passarProximo(pedido);
            return true;
        } else {
            System.out.println("    ✗ Estoque insuficiente para " + pedido.getProdutoId());
            pedido.setStatusEstoque("INDISPONÍVEL");
            return false;
        }
    }
}

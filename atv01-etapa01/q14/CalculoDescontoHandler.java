/**
 * Handler 2: Calcula desconto e preço final
 */
public class CalculoDescontoHandler extends HandlerAbstrato {
    
    private PoliticaDeDesconto politicaDesconto;
    
    public CalculoDescontoHandler(PoliticaDeDesconto politicaDesconto) {
        this.politicaDesconto = politicaDesconto;
    }
    
    @Override
    public boolean processar(Pedido pedido) {
        System.out.println("\n>>> [2] Processando: Cálculo de Desconto");
        
        double desconto = politicaDesconto.calcularDesconto(pedido);
        pedido.setDesconto(desconto);
        
        System.out.printf("    Valor original: R$ %.2f\n", pedido.getValor());
        System.out.printf("    Desconto aplicado: R$ %.2f\n", desconto);
        System.out.printf("    Valor final: R$ %.2f\n", pedido.getValorFinal());
        
        // Passa para o próximo handler
        passarProximo(pedido);
        return true;
    }
}

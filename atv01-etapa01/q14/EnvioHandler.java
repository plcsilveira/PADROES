/**
 * Handler 4: Prepara o envio do pedido
 */
public class EnvioHandler extends HandlerAbstrato {
    
    private GerenciadorDeEnvio gerenciadorEnvio;
    
    public EnvioHandler(GerenciadorDeEnvio gerenciadorEnvio) {
        this.gerenciadorEnvio = gerenciadorEnvio;
    }
    
    @Override
    public boolean processar(Pedido pedido) {
        System.out.println("\n>>> [4] Processando: Envio do Pedido");
        
        System.out.println("    Preparando envio para: " + pedido.getCliente());
        String codigoRastreamento = gerenciadorEnvio.agendarEnvio(pedido);
        
        System.out.println("    ✓ Envio agendado!");
        System.out.println("    Código de rastreamento: " + codigoRastreamento);
        pedido.setStatusEnvio("PROCESSADO");
        
        // Não há próximo handler (é o último)
        if (this.proximo != null) {
            passarProximo(pedido);
        }
        
        return true;
    }
}

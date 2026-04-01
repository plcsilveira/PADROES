/**
 * Q14 - Chain of Responsibility para Processamento de Pedidos
 * 
 * PADRÃO: Chain of Responsibility
 * Os diferentes handlers (verificação de estoque, cálculo de desconto,
 * processamento de pagamento, envio) formam uma cadeia onde cada um
 * processa sua parte e passa para o próximo.
 */

/**
 * Interface Handler - define o contrato para todos os processadores de pedidos
 */
public interface Handler {
    /**
     * Processa o pedido e passa para o próximo handler se necessário
     * @param pedido o pedido a processar
     * @return true se o pedido foi processado com sucesso, false caso contrário
     */
    boolean processar(Pedido pedido);
    
    /**
     * Define o próximo handler na cadeia
     */
    void setProximo(Handler proximo);
}

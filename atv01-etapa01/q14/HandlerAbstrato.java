/**
 * Classe abstrata para handlers concretos
 * Implementa a lógica comum de passar para o próximo handler
 */
public abstract class HandlerAbstrato implements Handler {
    protected Handler proximo;
    
    @Override
    public void setProximo(Handler proximo) {
        this.proximo = proximo;
    }
    
    /**
     * Passa o pedido para o próximo handler
     */
    protected void passarProximo(Pedido pedido) {
        if (this.proximo != null) {
            this.proximo.processar(pedido);
        }
    }
}

/**
 * Gerencia o envio de pedidos e gera códigos de rastreamento
 */
public interface GerenciadorDeEnvio {
    String agendarEnvio(Pedido pedido);
}

class GerenciadorDeEnvioSimples implements GerenciadorDeEnvio {
    private int contadorRastreamento = 1000;
    
    @Override
    public String agendarEnvio(Pedido pedido) {
        return "TRACK-" + (contadorRastreamento++);
    }
}

/**
 * Define a política de desconto de acordo com o valor do pedido
 */
public interface PoliticaDeDesconto {
    double calcularDesconto(Pedido pedido);
}

class DescontoProgressivo implements PoliticaDeDesconto {
    @Override
    public double calcularDesconto(Pedido pedido) {
        double valor = pedido.getValor();
        
        if (valor >= 1000) {
            return valor * 0.15; // 15% de desconto
        } else if (valor >= 500) {
            return valor * 0.10; // 10% de desconto
        } else if (valor >= 200) {
            return valor * 0.05; // 5% de desconto
        }
        
        return 0; // Sem desconto
    }
}

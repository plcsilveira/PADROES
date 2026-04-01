/**
 * Simula um estoque de produtos
 */
public class Estoque {
    
    public boolean temEstoque(String produtoId, int quantidade) {
        // Simula verificação de estoque
        // Para fins de exemplo, alguns produtos têm estoque, outros não
        return !produtoId.equals("PROD-005") && quantidade <= 100;
    }
    
    public void reservar(String produtoId, int quantidade) {
        System.out.println("    Estoque reservado para " + produtoId);
    }
}

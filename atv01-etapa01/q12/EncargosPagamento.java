/**
 * Estratégia de encargos para pagamentos: 1.5% do valor
 */
public class EncargosPagamento implements EstrategiaDeEncargos {
    @Override
    public double calcularEncargos(double valor) {
        return valor * 0.015;
    }
}

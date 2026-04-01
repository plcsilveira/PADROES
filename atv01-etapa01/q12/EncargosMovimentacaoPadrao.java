/**
 * Estratégia de encargos padrão: 1% do valor
 */
public class EncargosMovimentacaoPadrao implements EstrategiaDeEncargos {
    @Override
    public double calcularEncargos(double valor) {
        return valor * 0.01;
    }
}

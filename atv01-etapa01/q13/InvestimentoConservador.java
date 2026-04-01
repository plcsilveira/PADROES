/**
 * Estratégia Conservadora: sempre retorna 0.8% do valor investido
 */
public class InvestimentoConservador implements EstrategiaDeInvestimento {
    
    @Override
    public double calcularRetorno(double valor) {
        return valor * 0.008;
    }
    
    @Override
    public String toString() {
        return "Investimento Conservador (0.8%)";
    }
}

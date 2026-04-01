import java.util.Random;

/**
 * Estratégia Moderada: 50% de chances de retornar 2.5%, 50% de chances de retornar 0.7%
 */
public class InvestimentoModerado implements EstrategiaDeInvestimento {
    
    private Random random;
    
    public InvestimentoModerado() {
        this.random = new Random();
    }
    
    @Override
    public double calcularRetorno(double valor) {
        // 50% de chance: retorna o dobro se escolhido > 0.5
        if (random.nextDouble() > 0.5) {
            return valor * 0.025; // 2.5%
        } else {
            return valor * 0.007; // 0.7%
        }
    }
    
    @Override
    public String toString() {
        return "Investimento Moderado (50% de 2.5% ou 50% de 0.7%)";
    }
}

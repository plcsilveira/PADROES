import java.util.Random;

/**
 * Estratégia Arrojada: 20% de chances de retornar 5%, 30% de chances de retornar 3%,
 * e 50% de chances de retornar 0.6%
 */
public class InvestimentoArrojado implements EstrategiaDeInvestimento {
    
    private Random random;
    
    public InvestimentoArrojado() {
        this.random = new Random();
    }
    
    @Override
    public double calcularRetorno(double valor) {
        double chance = random.nextDouble();
        
        // 20% de chances: retorna 5%
        if (chance > 0.8) {
            return valor * 0.05;
        }
        // 30% de chances: retorna 3% (entre 0.5 e 0.8)
        else if (chance > 0.5) {
            return valor * 0.03;
        }
        // 50% de chances: retorna 0.6%
        else {
            return valor * 0.006;
        }
    }
    
    @Override
    public String toString() {
        return "Investimento Arrojado (20% de 5%, 30% de 3%, 50% de 0.6%)";
    }
}

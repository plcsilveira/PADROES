/**
 * Estratégia de encargos para depósitos: sem encargos
 */
public class EncargosDeposito implements EstrategiaDeEncargos {
    @Override
    public double calcularEncargos(double valor) {
        return 0;
    }
}

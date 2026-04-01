/**
 * Q13 - Sistema de Investimentos com Strategy Pattern
 * 
 * PADRÃO: Strategy
 * Os diferentes tipos de investimento (Conservador, Moderado, Arrojado)
 * são implementados como estratégias intercambiáveis.
 */

/**
 * Interface Strategy para diferentes estratégias de investimento
 */
public interface EstrategiaDeInvestimento {
    /**
     * Calcula o retorno percentual do investimento
     * @param valor o valor a ser investido
     * @return a percentagem de retorno (ex: 0.008 para 0.8%)
     */
    double calcularRetorno(double valor);
}

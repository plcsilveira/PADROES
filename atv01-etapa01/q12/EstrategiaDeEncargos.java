/**
 * Q12 - Refatoração de Herança para Composição
 * 
 * PROBLEMA COM O CÓDIGO ORIGINAL:
 * 1. O método getEncargos() em Deposito lança uma exceção, violando o Princípio de Substituição de Liskov (LSP)
 * 2. Uma subclasse não deveria alterar o contrato definido pela superclasse
 * 3. Isso causa fragilidade: código que funciona com Movimentacao pode quebrar com Deposito
 * 
 * SOLUÇÃO: Usar Composição com Strategy para calcular encargos
 * - Movimentacao é composta por uma estratégia de encargos
 * - Diferentes tipos de movimentação têm diferentes estratégias
 * - O cálculo de encargos é delegado para a estratégia apropriada
 * - Mais flexível e segue SOLID (Strategy Pattern)
 */

import java.util.Calendar;

/**
 * Interface Strategy para cálculo de encargos
 */
public interface EstrategiaDeEncargos {
    double calcularEncargos(double valor);
}

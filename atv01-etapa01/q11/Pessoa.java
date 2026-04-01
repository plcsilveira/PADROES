/**
 * Q11 - Refatoração usando Interface com Polimorfismo
 * 
 * PROBLEMA ORIGINAL: A classe PagadorDeFuncionario tinha 3 métodos praticamente idênticos,
 * diferenciando apenas os tipos de parâmetro. Isso violava o princípio DRY (Don't Repeat Yourself)
 * e criava dificuldade de manutenção.
 * 
 * SOLUÇÃO: Usar uma interface comum que define o contrato para todos os tipos de pessoas
 * (Chefe, Funcionario, Estagiario). Isso permite polimorfismo e eliminação da duplicação.
 */

public interface Pessoa {
    /**
     * Retorna o valor base de pagamento (salário, bolsa, etc)
     */
    double getValorBase();
    
    /**
     * Retorna os extras/adicionais (bônus, bonificações, auxílios, etc)
     */
    double getExtras();
    
    /**
     * Deposita o valor na conta da pessoa
     */
    void depositaNaConta(double valor);
}

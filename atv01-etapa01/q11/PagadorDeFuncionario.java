/**
 * REFATORAÇÃO COM POLIMORFISMO
 * 
 * ANTES: 3 métodos praticamente idênticos (pagaChefe, pagaFuncionario, pagaEstagiario)
 * DEPOIS: Um único método que funciona com qualquer Pessoa, usando polimorfismo
 * 
 * BENEFÍCIOS:
 * - Elimina duplicação de código
 * - Facilita manutenção
 * - Permite adicionar novos tipos de Pessoa sem modificar PagadorDeFuncionario
 * - Segue princípios SOLID (Open/Closed, Liskov Substitution)
 */

public class PagadorDeFuncionario {
    
    /**
     * Método genérico que paga qualquer tipo de Pessoa
     * O comportamento específico é determinado pela implementação de cada classe
     */
    public void pagar(Pessoa pessoa) {
        double valorTotal = pessoa.getValorBase() + pessoa.getExtras();
        pessoa.depositaNaConta(valorTotal);
    }
}

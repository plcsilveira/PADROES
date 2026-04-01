public class Chefe implements Pessoa {
    private String nome;
    private double salarioBase;
    private double bonificacoes;
    private Conta conta;
    
    public Chefe(String nome, double salarioBase, double bonificacoes, Conta conta) {
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.bonificacoes = bonificacoes;
        this.conta = conta;
    }
    
    @Override
    public double getValorBase() {
        return this.salarioBase;
    }
    
    @Override
    public double getExtras() {
        return this.bonificacoes;
    }
    
    @Override
    public void depositaNaConta(double valor) {
        this.conta.depositar(valor);
        System.out.println("Chefe " + this.nome + " recebeu R$ " + valor);
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public double getSalarioBase() {
        return salarioBase;
    }
    
    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }
    
    public double getBonificacoes() {
        return bonificacoes;
    }
    
    public void setBonificacoes(double bonificacoes) {
        this.bonificacoes = bonificacoes;
    }
    
    public Conta getConta() {
        return conta;
    }
    
    public void setConta(Conta conta) {
        this.conta = conta;
    }
}

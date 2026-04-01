public class Funcionario implements Pessoa {
    private String nome;
    private double salario;
    private double bonus;
    private Conta conta;
    
    public Funcionario(String nome, double salario, double bonus, Conta conta) {
        this.nome = nome;
        this.salario = salario;
        this.bonus = bonus;
        this.conta = conta;
    }
    
    @Override
    public double getValorBase() {
        return this.salario;
    }
    
    @Override
    public double getExtras() {
        return this.bonus;
    }
    
    @Override
    public void depositaNaConta(double valor) {
        this.conta.depositar(valor);
        System.out.println("Funcionário " + this.nome + " recebeu R$ " + valor);
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public double getSalario() {
        return salario;
    }
    
    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    public double getBonus() {
        return bonus;
    }
    
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    
    public Conta getConta() {
        return conta;
    }
    
    public void setConta(Conta conta) {
        this.conta = conta;
    }
}

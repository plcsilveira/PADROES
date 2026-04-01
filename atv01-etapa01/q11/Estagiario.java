public class Estagiario implements Pessoa {
    private String nome;
    private double bolsa;
    private double auxilios;
    private Conta conta;
    
    public Estagiario(String nome, double bolsa, double auxilios, Conta conta) {
        this.nome = nome;
        this.bolsa = bolsa;
        this.auxilios = auxilios;
        this.conta = conta;
    }
    
    @Override
    public double getValorBase() {
        return this.bolsa;
    }
    
    @Override
    public double getExtras() {
        return this.auxilios;
    }
    
    @Override
    public void depositaNaConta(double valor) {
        this.conta.depositar(valor);
        System.out.println("Estagiário " + this.nome + " recebeu R$ " + valor);
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public double getBolsa() {
        return bolsa;
    }
    
    public void setBolsa(double bolsa) {
        this.bolsa = bolsa;
    }
    
    public double getAuxilios() {
        return auxilios;
    }
    
    public void setAuxilios(double auxilios) {
        this.auxilios = auxilios;
    }
    
    public Conta getConta() {
        return conta;
    }
    
    public void setConta(Conta conta) {
        this.conta = conta;
    }
}

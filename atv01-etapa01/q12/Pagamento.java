import java.util.Calendar;

/**
 * Pagamento agora é composição, não herança
 */
public class Pagamento {
    private double valor;
    private Conta conta;
    private Calendar data;
    private String favorecido;
    private String formaDePagamento;
    private EstrategiaDeEncargos estrategiaEncargos;
    
    public Pagamento(double valor, Conta conta, Calendar data,
                     String favorecido, String formaDePagamento) {
        this.valor = valor;
        this.conta = conta;
        this.data = data;
        this.favorecido = favorecido;
        this.formaDePagamento = formaDePagamento;
        // Usa a estratégia padrão para pagamentos
        this.estrategiaEncargos = new EncargosPagamento();
    }
    
    public double getEncargos() {
        return this.estrategiaEncargos.calcularEncargos(this.valor);
    }
    
    public double getValor() {
        return valor;
    }
    
    public void setValor(double valor) {
        this.valor = valor;
    }
    
    public Conta getConta() {
        return conta;
    }
    
    public void setConta(Conta conta) {
        this.conta = conta;
    }
    
    public Calendar getData() {
        return data;
    }
    
    public void setData(Calendar data) {
        this.data = data;
    }
    
    public String getFavorecido() {
        return favorecido;
    }
    
    public void setFavorecido(String favorecido) {
        this.favorecido = favorecido;
    }
    
    public String getFormaDePagamento() {
        return formaDePagamento;
    }
    
    public void setFormaDePagamento(String formaDePagamento) {
        this.formaDePagamento = formaDePagamento;
    }
    
    public EstrategiaDeEncargos getEstrategiaEncargos() {
        return estrategiaEncargos;
    }
    
    public void setEstrategiaEncargos(EstrategiaDeEncargos estrategiaEncargos) {
        this.estrategiaEncargos = estrategiaEncargos;
    }
}

import java.util.Calendar;

/**
 * Classe que agora usa Composição em vez de Herança
 * A estratégia de encargos é injetada, não herdada
 */
public class Movimentacao {
    private double valor;
    private Conta conta;
    private Calendar data;
    private EstrategiaDeEncargos estrategiaEncargos;
    
    public Movimentacao(double valor, Conta conta, Calendar data, 
                        EstrategiaDeEncargos estrategiaEncargos) {
        this.valor = valor;
        this.conta = conta;
        this.data = data;
        this.estrategiaEncargos = estrategiaEncargos;
    }
    
    /**
     * Calcula encargos delegando para a estratégia
     */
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
    
    public EstrategiaDeEncargos getEstrategiaEncargos() {
        return estrategiaEncargos;
    }
    
    public void setEstrategiaEncargos(EstrategiaDeEncargos estrategiaEncargos) {
        this.estrategiaEncargos = estrategiaEncargos;
    }
}

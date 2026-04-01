import java.util.Calendar;

/**
 * Deposito agora é composição, não herança
 */
public class Deposito {
    private double valor;
    private Conta conta;
    private Calendar data;
    private String numeroEnvelope;
    private EstrategiaDeEncargos estrategiaEncargos;
    
    public Deposito(double valor, Conta conta, Calendar data, String numeroEnvelope) {
        this.valor = valor;
        this.conta = conta;
        this.data = data;
        this.numeroEnvelope = numeroEnvelope;
        // Usa a estratégia de sem encargos para depósitos
        this.estrategiaEncargos = new EncargosDeposito();
    }
    
    /**
     * Não lança mais exceção. Retorna 0 através da estratégia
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
    
    public String getNumeroEnvelope() {
        return numeroEnvelope;
    }
    
    public void setNumeroEnvelope(String numeroEnvelope) {
        this.numeroEnvelope = numeroEnvelope;
    }
    
    public EstrategiaDeEncargos getEstrategiaEncargos() {
        return estrategiaEncargos;
    }
    
    public void setEstrategiaEncargos(EstrategiaDeEncargos estrategiaEncargos) {
        this.estrategiaEncargos = estrategiaEncargos;
    }
}

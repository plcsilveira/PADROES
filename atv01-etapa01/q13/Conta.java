/**
 * Conta Bancária com suporte a investimentos
 */
public class Conta {
    private String numero;
    private double saldo;
    
    public Conta(String numero, double saldoInicial) {
        this.numero = numero;
        this.saldo = saldoInicial;
    }
    
    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }
    
    public void sacar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
        }
    }
    
    public void adicionarAoSaldo(double valor) {
        this.saldo += valor;
    }
    
    public double getComprobante() {
        return this.saldo;
    }
    
    public String getNumero() {
        return numero;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}

/**
 * Representa um pedido no sistema
 */
public class Pedido {
    private int id;
    private String cliente;
    private double valor;
    private int quantidade;
    private String produtoId;
    private double desconto;
    private String statusPagamento;
    private String statusEnvio;
    private String statusEstoque;
    
    public Pedido(int id, String cliente, String produtoId, int quantidade, double valorUnitario) {
        this.id = id;
        this.cliente = cliente;
        this.produtoId = produtoId;
        this.quantidade = quantidade;
        this.valor = valorUnitario * quantidade;
        this.desconto = 0;
        this.statusPagamento = "PENDENTE";
        this.statusEnvio = "PENDENTE";
        this.statusEstoque = "PENDENTE";
    }
    
    public int getId() {
        return id;
    }
    
    public String getCliente() {
        return cliente;
    }
    
    public double getValor() {
        return valor;
    }
    
    public int getQuantidade() {
        return quantidade;
    }
    
    public String getProdutoId() {
        return produtoId;
    }
    
    public double getDesconto() {
        return desconto;
    }
    
    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }
    
    public String getStatusPagamento() {
        return statusPagamento;
    }
    
    public void setStatusPagamento(String statusPagamento) {
        this.statusPagamento = statusPagamento;
    }
    
    public String getStatusEnvio() {
        return statusEnvio;
    }
    
    public void setStatusEnvio(String statusEnvio) {
        this.statusEnvio = statusEnvio;
    }
    
    public String getStatusEstoque() {
        return statusEstoque;
    }
    
    public void setStatusEstoque(String statusEstoque) {
        this.statusEstoque = statusEstoque;
    }
    
    public double getValorFinal() {
        return valor - desconto;
    }
    
    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", cliente='" + cliente + '\'' +
                ", produtoId='" + produtoId + '\'' +
                ", quantidade=" + quantidade +
                ", valor=R$" + String.format("%.2f", valor) +
                ", desconto=R$" + String.format("%.2f", desconto) +
                ", valorFinal=R$" + String.format("%.2f", getValorFinal()) +
                ", statusEstoque='" + statusEstoque + '\'' +
                ", statusPagamento='" + statusPagamento + '\'' +
                ", statusEnvio='" + statusEnvio + '\'' +
                '}';
    }
}

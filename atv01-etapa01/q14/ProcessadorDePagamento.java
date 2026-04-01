/**
 * Processa pagamentos
 */
public interface ProcessadorDePagamento {
    boolean processar(double valor);
}

class ProcessadorDePagamentoPadrao implements ProcessadorDePagamento {
    @Override
    public boolean processar(double valor) {
        // Simula sucesso no processamento
        return valor > 0 && valor < 1000000;
    }
}

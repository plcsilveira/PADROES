/**
 * Sistema de Processamento de Pedidos usando Chain of Responsibility
 * 
 * Orquesta a cadeia de handlers que processam o pedido passo a passo
 */
public class SistemaDeProcessamentoDePedidos {
    
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE PROCESSAMENTO DE PEDIDOS ===");
        System.out.println("Usando padrão: Chain of Responsibility\n");
        
        // Criar dependências
        Estoque estoque = new Estoque();
        PoliticaDeDesconto politicaDesconto = new DescontoProgressivo();
        ProcessadorDePagamento processadorPagamento = new ProcessadorDePagamentoPadrao();
        GerenciadorDeEnvio gerenciadorEnvio = new GerenciadorDeEnvioSimples();
        
        // Criar a cadeia de handlers
        Handler verificacao = new VerificacaoEstoqueHandler(estoque);
        Handler calculo = new CalculoDescontoHandler(politicaDesconto);
        Handler pagamento = new ProcessamentoPagamentoHandler(processadorPagamento);
        Handler envio = new EnvioHandler(gerenciadorEnvio);
        
        // Encadear os handlers
        verificacao.setProximo(calculo);
        calculo.setProximo(pagamento);
        pagamento.setProximo(envio);
        
        // Processar pedidos de teste
        System.out.println("\n========================================");
        System.out.println("TESTE 1: Pedido com estoque disponível");
        System.out.println("========================================");
        Pedido pedido1 = new Pedido(1, "João Silva", "PROD-001", 5, 150.00);
        verificacao.processar(pedido1);
        exibirResumo(pedido1);
        
        System.out.println("\n========================================");
        System.out.println("TESTE 2: Pedido com desconto");
        System.out.println("========================================");
        Pedido pedido2 = new Pedido(2, "Maria Santos", "PROD-002", 10, 100.00);
        verificacao.processar(pedido2);
        exibirResumo(pedido2);
        
        System.out.println("\n========================================");
        System.out.println("TESTE 3: Pedido com estoque insuficiente");
        System.out.println("========================================");
        Pedido pedido3 = new Pedido(3, "Pedro Costa", "PROD-005", 2, 200.00);
        verificacao.processar(pedido3);
        exibirResumo(pedido3);
        
        System.out.println("\n========================================");
        System.out.println("TESTE 4: Pedido com grande desconto");
        System.out.println("========================================");
        Pedido pedido4 = new Pedido(4, "Ana Oliveira", "PROD-003", 50, 50.00);
        verificacao.processar(pedido4);
        exibirResumo(pedido4);
    }
    
    private static void exibirResumo(Pedido pedido) {
        System.out.println("\n{RESUMO DO PEDIDO}");
        System.out.println(pedido);
    }
}

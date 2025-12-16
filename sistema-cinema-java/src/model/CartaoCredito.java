package model;

/**
 * Implementação de pagamento com cartão de crédito
 * Simula o processamento de transação com cartão
 * É o pagamento tradicional que todo mundo conhece! 💳
 */
public class CartaoCredito implements Pagar {
    
    // Dados necessários para uma transação com cartão
    private double valor;        // Quanto vai cobrar
    private String numeroCartao; // Os 16 dígitos (mas a gente mascara!)
    private String nomeTitular;  // Nome no cartão
    private String dataValidade; // MM/AA
    private String cvv;          // Os 3 dígitos secretos atrás
    
    // Construtor simplificado - usa dados de teste
    // Útil para desenvolvimento e testes
    public CartaoCredito(double valor) {
        this(valor, "0000 0000 0000 0000", "TITULAR TESTE", "12/30", "123");
    }
    
    // Construtor completo - com todos os dados reais
    public CartaoCredito(double valor, String numeroCartao, String nomeTitular, 
                         String dataValidade, String cvv) {
        this.valor = valor;
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
        this.dataValidade = dataValidade;
        this.cvv = cvv;
    }
    
    @Override
    public void pagar() throws Exception {
        // Início do processamento do cartão
        System.out.println("=".repeat(40));
        System.out.println("💳 PROCESSANDO PAGAMENTO COM CARTÃO");
        System.out.println("=".repeat(40));
        
        // Mostra os dados da transação (com segurança!)
        System.out.println("📋 Dados da transação:");
        System.out.printf(" - Valor: R$ %.2f%n", valor);
        
        // MASCARAMENTO DO NÚMERO DO CARTÃO - IMPORTANTE PARA SEGURANÇA!
        // Mostra só os últimos 4 dígitos, resto fica como ****
        String cartaoMascarado = "**** **** **** " + 
            numeroCartao.substring(numeroCartao.length() - 4);
        System.out.printf(" - Cartão: %s%n", cartaoMascarado);
        System.out.printf(" - Titular: %s%n", nomeTitular);
        
        System.out.println(" - Status: Processando...");
        
        try {
            // Simulação do processamento na rede de cartões
            // Mostra "..." com pausas para parecer real
            for (int i = 0; i < 3; i++) {
                System.out.print(".");
                Thread.sleep(500); // Espera meio segundo entre cada ponto
            }
            System.out.println();
            
            // Simulação da autorização pela operadora do cartão
            // 90% de chance de sucesso, 10% de falha (como na vida real!)
            if (Math.random() > 0.1) {
                System.out.println("✅ PAGAMENTO AUTORIZADO COM SUCESSO!");
                System.out.println("📧 Comprovante enviado por e-mail"); // Feature extra!
            } else {
                // Nos 10% que falham, simula recusa pela operadora
                throw new Exception("❌ Transação não autorizada pelo emissor");
            }
            
        } catch (InterruptedException e) {
            // Raro: se a thread for interrompida durante o sleep
            Thread.currentThread().interrupt(); // Restaura flag de interrupção
            throw new Exception("❌ Processamento interrompido");
        }
        
        System.out.println("=".repeat(40)); // Fecha bonitinho
    }
    
    // Getters (não temos setters - dados do cartão não mudam após criação)
    public double getValor() { return valor; }
    public String getNumeroCartao() { return numeroCartao; }
    public String getNomeTitular() { return nomeTitular; }
    public String getDataValidade() { return dataValidade; }
    public String getCvv() { return cvv; }
}
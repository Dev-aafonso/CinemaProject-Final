package model;

/**
 * Implementação de pagamento em dinheiro na bilheteria
 */
public class PagamentoDinheiro implements Pagar {
    
    private double valor;
    
    public PagamentoDinheiro(double valor) {
        this.valor = valor;
    }
    
    @Override
    public void pagar() throws Exception {
        System.out.println("\n💵 PAGAMENTO EM DINHEIRO");
        System.out.println("═".repeat(40));
        System.out.println("💰 Valor a pagar: R$ " + String.format("%.2f", valor));
        System.out.println("📌 Dirija-se à bilheteria para realizar o pagamento");
        System.out.println("⏰ Ingressos reservados por 30 minutos");
        System.out.println("✅ Aguarde a confirmação do atendente");
        System.out.println("═".repeat(40));
    }
    
    public double getValor() {
        return valor;
    }
}
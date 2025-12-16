package model;

/**
 * Interface para estratégias de pagamento
 * Implementa o padrão Strategy para diferentes formas de pagamento
 */
public interface Pagar {
    /**
     * Processa o pagamento
     * @throws Exception se houver erro no pagamento
     */
    void pagar() throws Exception;
}
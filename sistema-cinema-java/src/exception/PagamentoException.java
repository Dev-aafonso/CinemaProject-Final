package exception;

/**
 * Exceção para problemas durante o processamento de pagamento
 * Herda de CinemaException
 */
public class PagamentoException extends CinemaException {
    public PagamentoException(String message) {
        super(message);
    }
}
package exception;

/**
 * Exceção para quando uma sessão está esgotada
 * Herda de CinemaException
 */
public class SessaoEsgotadaException extends CinemaException {
    public SessaoEsgotadaException(String message) {
        super(message);
    }
}
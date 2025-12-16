package exception;

/**
 * Exceção base para todos os erros do sistema de cinema
 * Todas nossas exceções específicas herdam desta
 */
public class CinemaException extends Exception {
    public CinemaException(String message) {
        super(message); // Chama construtor da classe pai (Exception)
    }
}
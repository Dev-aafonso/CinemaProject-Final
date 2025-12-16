package exception;

/**
 * Exceção para quando um filme não é encontrado no catálogo
 * Herda de CinemaException - é um tipo específico de erro
 */
public class FilmeNaoEncontradoException extends CinemaException {
    public FilmeNaoEncontradoException(String message) {
        super(message); // Passa a mensagem para a classe pai
    }
}
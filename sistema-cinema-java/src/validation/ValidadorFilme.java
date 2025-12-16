package validation;

import model.Filme;
import exception.CinemaException;

/**
 * Classe utilitária para validação de objetos Filme
 * Validações específicas para filmes
 */
public class ValidadorFilme {
    
    public static void validarFilme(Filme filme) throws CinemaException {
        // Passo 1: Verifica se o filme não é nulo
        if (filme == null) {
            throw new CinemaException("Filme não pode ser nulo");
        }
        
        // Passo 2: Verifica título
        if (filme.getTitulo() == null || filme.getTitulo().trim().isEmpty()) {
            throw new CinemaException("Título do filme é obrigatório");
        }
        
        // Passo 3: Verifica gênero
        if (filme.getGenero() == null || filme.getGenero().trim().isEmpty()) {
            throw new CinemaException("Gênero do filme é obrigatório");
        }
        
        // Passo 4: Valida duração usando o ValidadorEntrada
        ValidadorEntrada.validarDuracao(filme.getDuracao());
        
        // Passo 5: Verifica se tem pelo menos uma sessão
        if (filme.getSessoes() == null || filme.getSessoes().isEmpty()) {
            throw new CinemaException("Filme deve ter pelo menos uma sessão");
        }
    }
}
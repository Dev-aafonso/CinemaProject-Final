package validation;

import exception.CinemaException;

/**
 * Classe utilitária para validação de entradas do usuário
 * É como um "fiscal" que verifica se tudo está correto antes de processar
 */
public class ValidadorEntrada {
    
    // Valida formato de horário (HH:MM)
    public static void validarHorario(String horario) throws CinemaException {
        // Expressão regular para validar horário 24h
        // ^([0-1]?[0-9]|2[0-3]):[0-5][0-9]$
        // Explica: 
        // ^ = começo da string
        // ([0-1]?[0-9]|2[0-3]) = hora: 0-19 ou 20-23
        // : = separador
        // [0-5][0-9] = minutos: 00-59
        // $ = fim da string
        if (!horario.matches("^([0-1]?[0-9]|2[0-3]):[0-5][0-9]$")) {
            throw new CinemaException("Formato de horário inválido! Use HH:MM (ex: 19:30)");
        }
    }
    
    // Valida se preço é positivo
    public static void validarPreco(double preco) throws CinemaException {
        if (preco <= 0) {
            throw new CinemaException("Preço deve ser maior que zero");
        }
    }
    
    // Valida duração do filme (entre 1 e 300 minutos)
    public static void validarDuracao(int duracao) throws CinemaException {
        if (duracao <= 0 || duracao > 300) {
            throw new CinemaException("Duração deve estar entre 1 e 300 minutos");
        }
    }
    
    // Valida número de vagas (entre 1 e 200)
    public static void validarVagas(int vagas) throws CinemaException {
        if (vagas <= 0 || vagas > 200) {
            throw new CinemaException("Número de vagas deve estar entre 1 e 200");
        }
    }
    
    // Valida número da sala (entre 1 e 20)
    public static void validarSala(int sala) throws CinemaException {
        if (sala <= 0 || sala > 20) {
            throw new CinemaException("Número da sala deve estar entre 1 e 20");
        }
    }
    
    // Valida quantidade de ingressos por compra (entre 1 e 10)
    public static void validarQuantidadeIngressos(int quantidade) throws CinemaException {
        if (quantidade <= 0 || quantidade > 10) {
            throw new CinemaException("Quantidade de ingressos deve estar entre 1 e 10");
        }
    }
}
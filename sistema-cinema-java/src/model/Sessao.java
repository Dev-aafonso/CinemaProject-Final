package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Representa uma sessão de cinema
 * Contém informações sobre horário, preço, sala e disponibilidade
 */
public class Sessao implements Serializable {
    // Serializable permite salvar esse objeto em arquivo!
    
    // Dados básicos de uma sessão:
    private String horario;       // "19:30", "21:00", etc.
    private double preco;         // Quanto custa o ingresso
    private int sala;             // Sala 1, 2, 3...
    private int vagasDisponiveis; // Quantas cadeiras ainda livres
    private int vagasTotais;      // Quantas cadeiras a sala tem
    private LocalDate data;       // Que dia é a sessão
    private String tipoSessao;    // 2D, 3D, IMAX...
    private boolean legendado;    // Tem legenda ou é dublado?
    
    // Construtor simplificado - assume data de hoje, 2D, não legendado
    public Sessao(String horario, double preco, int sala, int vagasTotais) {
        this(horario, preco, sala, vagasTotais, LocalDate.now(), "2D", false);
    }
    
    // Construtor completo - você especifica tudo
    public Sessao(String horario, double preco, int sala, int vagasTotais,
                  LocalDate data, String tipoSessao, boolean legendado) {
        this.horario = horario;
        this.preco = preco;
        this.sala = sala;
        this.vagasTotais = vagasTotais;
        this.vagasDisponiveis = vagasTotais; // Começa com todas vagas disponíveis
        this.data = data;
        this.tipoSessao = tipoSessao;
        this.legendado = legendado;
    }
    
    // Método importante: verifica se ainda dá tempo de comprar ingresso
    public boolean isDisponivelParaCompra() {
        LocalTime horarioSessao = LocalTime.parse(horario); // Converte string pra horário
        LocalTime agora = LocalTime.now();                  // Horário atual
        
        // Duas condições para estar disponível:
        // 1. Tem que ter vagas
        // 2. A sessão tem que ser no futuro (com 30min de margem)
        return vagasDisponiveis > 0 && 
               (data.isAfter(LocalDate.now()) || 
                (data.isEqual(LocalDate.now()) && horarioSessao.isAfter(agora.plusMinutes(30))));
        // Note: não vendemos ingresso se faltar menos de 30min para a sessão!
    }
    
    // Reserva vagas - tipo "bloqueia" essas cadeiras
    public boolean reservarVagas(int quantidade) {
        // Só reserva se tiver vagas suficientes E quantidade positiva
        if (quantidade <= vagasDisponiveis && quantidade > 0) {
            vagasDisponiveis -= quantidade; // Diminui as vagas disponíveis
            return true; // Sucesso!
        }
        return false; // Falhou
    }
    
    // Libera vagas - se o pagamento falhar, por exemplo
    public void liberarVagas(int quantidade) {
        // Só libera se não ultrapassar o total da sala
        if (vagasDisponiveis + quantidade <= vagasTotais) {
            vagasDisponiveis += quantidade; // Aumenta as vagas disponíveis
        }
    }
    
    // Calcula quantos % da sala já está ocupada
    public double getTaxaOcupacao() {
        return ((vagasTotais - vagasDisponiveis) * 100.0) / vagasTotais;
    }
    
    // Getters e Setters (apenas alguns tem setter)
    public String getHorario() { return horario; }
    public double getPreco() { return preco; }
    public int getSala() { return sala; }
    public int getVagasDisponiveis() { return vagasDisponiveis; }
    public int getVagasTotais() { return vagasTotais; }
    public LocalDate getData() { return data; }
    public String getTipoSessao() { return tipoSessao; }
    public boolean isLegendado() { return legendado; }
    
    public void setPreco(double preco) { this.preco = preco; } // Pode mudar preço
    public void setHorario(String horario) { this.horario = horario; } // Pode mudar horário
    
    @Override
    public String toString() {
        // Formata bonitinho para mostrar na tela
        return String.format("%s - Sala %d (%s%s) - R$ %.2f (%d/%d vagas - %.1f%% ocupado)",
            horario, sala, tipoSessao, legendado ? " Legendado" : "",
            preco, vagasDisponiveis, vagasTotais, getTaxaOcupacao());
        // Exemplo: "19:30 - Sala 1 (2D) - R$ 25.00 (45/50 vagas - 10.0% ocupado)"
    }
}
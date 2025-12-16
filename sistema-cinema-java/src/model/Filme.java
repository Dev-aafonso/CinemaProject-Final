package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa um filme no sistema de cinema
 * Contém informações do filme e suas sessões
 */
public class Filme implements Serializable {
    
    // Informações do filme:
    private String titulo;          // Nome do filme
    private String genero;          // Ação, Comédia, Drama...
    private int duracao;            // Em minutos
    private String diretor;         // Quem dirigiu
    private String classificacao;   // Livre, 12, 16, 18...
    private List<Sessao> sessoes;   // Lista de sessões desse filme
    
    // Construtor simplificado - assume diretor desconhecido e classificação livre
    public Filme(String titulo, String genero, int duracao) {
        this(titulo, genero, duracao, "Desconhecido", "Livre");
    }
    
    // Construtor completo - você especifica tudo
    public Filme(String titulo, String genero, int duracao, 
                 String diretor, String classificacao) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracao = duracao;
        this.diretor = diretor;
        this.classificacao = classificacao;
        this.sessoes = new ArrayList<>(); // Lista vazia inicialmente
    }
    
    /**
     * Adiciona uma sessão ao filme
     */
    public void adicionarSessao(Sessao sessao) {
        sessoes.add(sessao); // Simplesmente adiciona na lista
    }
    
    /**
     * Remove uma sessão do filme
     */
    public void removerSessao(Sessao sessao) {
        sessoes.remove(sessao); // Remove da lista
    }
    
    /**
     * Retorna apenas as sessões disponíveis para compra
     * Filtra as que ainda têm vagas e horário futuro
     */
    public List<Sessao> getSessoesDisponiveis() {
        List<Sessao> disponiveis = new ArrayList<>();
        for (Sessao sessao : sessoes) {
            if (sessao.isDisponivelParaCompra()) {
                disponiveis.add(sessao); // Só adiciona se estiver disponível
            }
        }
        return disponiveis;
    }
    
    /**
     * Calcula o preço médio das sessões deste filme
     * Útil para estatísticas e decisões de preço
     */
    public double getPrecoMedio() {
        if (sessoes.isEmpty()) return 0; // Evita divisão por zero
        double soma = 0;
        for (Sessao sessao : sessoes) {
            soma += sessao.getPreco(); // Soma todos os preços
        }
        return soma / sessoes.size(); // Divide pela quantidade
    }
    
    /**
     * Retorna o total de vagas disponíveis em todas as sessões
     * Útil para saber quantos ingressos ainda pode vender
     */
    public int getTotalVagasDisponiveis() {
        int total = 0;
        for (Sessao sessao : sessoes) {
            total += sessao.getVagasDisponiveis(); // Soma as vagas de cada sessão
        }
        return total;
    }
    
    /**
     * Exibe todas as sessões do filme de forma bonita
     */
    public void exibirSessoes() {
        if (sessoes.isEmpty()) {
            System.out.println("❌ Nenhuma sessão disponível para este filme");
            return;
        }
        
        System.out.println("\n🎭 SESSÕES DISPONÍVEIS PARA: " + titulo);
        System.out.println("=".repeat(60)); // Linha de 60 "="
        
        List<Sessao> disponiveis = getSessoesDisponiveis();
        if (disponiveis.isEmpty()) {
            System.out.println("⚠️  Todas as sessões estão esgotadas ou encerradas");
        } else {
            // Mostra cada sessão numerada
            for (int i = 0; i < disponiveis.size(); i++) {
                System.out.printf("%2d. %s%n", i + 1, disponiveis.get(i));
                // %2d formata o número com 2 dígitos (alinhado à direita)
            }
        }
        System.out.println("=".repeat(60));
    }
    
    /**
     * Obtém uma sessão pelo índice (começando em 1, não em 0)
     * Mais intuitivo para o usuário
     */
    public Sessao getSessao(int indice) {
        if (indice >= 1 && indice <= sessoes.size()) {
            return sessoes.get(indice - 1); // -1 porque lista começa em 0
        }
        return null; // Índice inválido retorna null
    }
    
    // ========== GETTERS ==========
    // Apenas getters, sem setters - depois de criado, não muda mais
    
    public String getTitulo() {
        return titulo;
    }
    
    public String getGenero() {
        return genero;
    }
    
    public int getDuracao() {
        return duracao;
    }
    
    public String getDiretor() {
        return diretor;
    }
    
    public String getClassificacao() {
        return classificacao;
    }
    
    // Retorna uma CÓPIA da lista para ninguém modificar a original
    public List<Sessao> getSessoes() {
        return new ArrayList<>(sessoes); // Cria nova lista com os mesmos elementos
    }
    
    public int getQuantidadeSessoes() {
        return sessoes.size();
    }
    
    @Override
    public String toString() {
        // Formatação bonita para mostrar o filme
        return String.format("%s (%s - %dmin) - Dir: %s - Class: %s",
            titulo, genero, duracao, diretor, classificacao);
    }
    
    // Dois filmes são iguais se tiverem o mesmo título (ignorando maiúsc/minúsc)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // Mesma referência na memória
        if (obj == null || getClass() != obj.getClass()) return false; // Tipos diferentes
        Filme other = (Filme) obj;
        return titulo.equalsIgnoreCase(other.titulo); // Compara títulos (case insensitive)
    }
    
    // hashCode deve ser consistente com equals
    @Override
    public int hashCode() {
        return titulo.toLowerCase().hashCode(); // Usa título em minúsculas
    }
}
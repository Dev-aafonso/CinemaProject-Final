package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Catálogo de filmes do sistema
 * Gerencia a lista de filmes disponíveis
 * É nossa "prateleira de DVDs" virtual com todos os filmes que temos!
 */
public class CatalogoFilmes {
    
    private List<Filme> filmesDisponiveis; // Lista de todos os filmes
    
    // Construtor: cria o catálogo e já inicializa com alguns filmes
    public CatalogoFilmes() {
        this.filmesDisponiveis = new ArrayList<>();
        inicializarCatalogo(); // Popula com filmes de exemplo
    }
    
    // Método privado que cria um catálogo inicial para demonstração
    private void inicializarCatalogo() {
        // Filme 1 - Ação
        Filme filme1 = new Filme("O Vingador Silencioso", "Ação", 120);
        filme1.adicionarSessao(new Sessao("19:00", 25.00, 1, 50));
        filme1.adicionarSessao(new Sessao("21:30", 30.00, 1, 30));
        filmesDisponiveis.add(filme1);
        
        // Filme 2 - Romance  
        Filme filme2 = new Filme("A Dança das Estrelas", "Romance", 105);
        filme2.adicionarSessao(new Sessao("18:30", 22.00, 3, 60));
        filme2.adicionarSessao(new Sessao("21:00", 25.00, 3, 45));
        filmesDisponiveis.add(filme2);
        
        // Filme 3 - Ação (outro)
        Filme filme3 = new Filme("Missão Impossível", "Ação", 135);
        filme3.adicionarSessao(new Sessao("19:15", 28.00, 4, 35));
        filme3.adicionarSessao(new Sessao("22:00", 32.00, 4, 25));
        filmesDisponiveis.add(filme3);
        
        // Filme 4 - Animação
        Filme filme4 = new Filme("O Rei Leão", "Animação", 90);
        filme4.adicionarSessao(new Sessao("16:00", 20.00, 5, 70));
        filmesDisponiveis.add(filme4);
        
        // Filme 5 - Ação blockbuster
        Filme filme5 = new Filme("Vingadores: Ultimato", "Ação", 180);
        filme5.adicionarSessao(new Sessao("19:30", 35.00, 6, 20));
        filmesDisponiveis.add(filme5);
    }
    
    // Mostra o catálogo de forma simples (apenas títulos)
    public void exibirCatalogo() {
        System.out.println("\n🎬 CATÁLOGO DE FILMES DISPONÍVEIS:");
        System.out.println("=========================================");
        
        if (filmesDisponiveis.isEmpty()) {
            System.out.println("📭 Nenhum filme disponível no momento");
            return;
        }
        
        // Lista todos os filmes com número
        for (int i = 0; i < filmesDisponiveis.size(); i++) {
            Filme filme = filmesDisponiveis.get(i);
            System.out.println((i + 1) + ". " + filme.getTitulo() + 
                             " (" + filme.getGenero() + " - " + 
                             filme.getDuracao() + "min)");
            System.out.println("   Sessões disponíveis: " + filme.getQuantidadeSessoes());
        }
        
        System.out.println("=========================================");
    }
    
    // Seleciona um filme pelo índice (começando em 1)
    public Filme selecionarFilme(int indice) {
        if (indice >= 1 && indice <= filmesDisponiveis.size()) {
            return filmesDisponiveis.get(indice - 1); // -1 porque lista começa em 0
        }
        return null; // Índice inválido
    }
    
    // Retorna quantidade total de filmes
    public int getQuantidadeFilmes() {
        return filmesDisponiveis.size();
    }
    
    // Adiciona um novo filme ao catálogo
    public void adicionarFilme(Filme filme) {
        filmesDisponiveis.add(filme);
    }

    // Mostra o catálogo com MUITOS detalhes de cada filme
    public void exibirCatalogoDetalhado() {
        System.out.println("\n🎬 CATÁLOGO DETALHADO DE FILMES:");
        System.out.println("══════════════════════════════════════════");
        
        if (filmesDisponiveis.isEmpty()) {
            System.out.println("📭 Nenhum filme disponível no momento");
            return;
        }
        
        // Para cada filme, mostra informações completas
        for (int i = 0; i < filmesDisponiveis.size(); i++) {
            Filme filme = filmesDisponiveis.get(i);
            System.out.println("\n" + (i + 1) + ". " + filme.getTitulo().toUpperCase());
            System.out.println("   ═════════════════════════════════════");
            System.out.println("   Gênero: " + filme.getGenero());
            System.out.println("   Duração: " + filme.getDuracao() + " minutos");
            System.out.println("   Diretor: " + filme.getDiretor());
            System.out.println("   Classificação: " + filme.getClassificacao());
            System.out.println("   Preço médio: R$ " + String.format("%.2f", filme.getPrecoMedio()));
            System.out.println("   Sessões disponíveis: " + filme.getQuantidadeSessoes());
            
            // Mostra as 3 primeiras sessões (ou menos se tiver menos)
            List<Sessao> sessoes = filme.getSessoes();
            if (!sessoes.isEmpty()) {
                System.out.println("   Próximas sessões:");
                for (int j = 0; j < Math.min(3, sessoes.size()); j++) {
                    System.out.println("     • " + sessoes.get(j)); // Usa o toString() da Sessao
                }
            }
        }
        System.out.println("\n══════════════════════════════════════════");
    }
}
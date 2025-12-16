package service;

import model.Filme;
import model.Sessao;
import repository.CinemaRepository;
import exception.CinemaException;
import validation.ValidadorFilme;
import java.util.List;
import java.util.ArrayList;

/**
 * Serviço para gerenciamento do catálogo de filmes
 * Contém a lógica de negócio para operações do catálogo
 */
public class CatalogoService {
    
    // Lista de filmes em memória
    private List<Filme> filmes;
    // Repositório para persistência
    private CinemaRepository repository;
    
    // Construtor: inicializa o serviço carregando os filmes
    public CatalogoService(CinemaRepository repository) throws Exception {
        this.repository = repository;
        this.filmes = repository.carregarCatalogo(); // Tenta carregar do arquivo
        
        // Se o arquivo estiver vazio (primeira execução), cria catálogo padrão
        if (filmes.isEmpty()) {
            inicializarCatalogoPadrao();  // Cria alguns filmes de exemplo
            repository.salvarCatalogo(filmes); // Salva no arquivo
        }
    }
    
    // Método privado que cria um catálogo inicial para testes
    private void inicializarCatalogoPadrao() {
        // Filme 1: ação
        Filme filme1 = new Filme("O Vingador Silencioso", "Ação", 120);
        filme1.adicionarSessao(new Sessao("19:00", 25.00, 1, 50));
        filme1.adicionarSessao(new Sessao("21:30", 30.00, 1, 30));
        filmes.add(filme1);
        
        // Filme 2: romance  
        Filme filme2 = new Filme("A Dança das Estrelas", "Romance", 105);
        filme2.adicionarSessao(new Sessao("18:30", 22.00, 3, 60));
        filme2.adicionarSessao(new Sessao("21:00", 25.00, 3, 45));
        filmes.add(filme2);
        
        // Filme 3: mais ação
        Filme filme3 = new Filme("Missão Impossível", "Ação", 135);
        filme3.adicionarSessao(new Sessao("19:15", 28.00, 4, 35));
        filme3.adicionarSessao(new Sessao("22:00", 32.00, 4, 25));
        filmes.add(filme3);
        
        // Filme 4: animação
        Filme filme4 = new Filme("O Rei Leão", "Animação", 90);
        filme4.adicionarSessao(new Sessao("16:00", 20.00, 5, 70));
        filmes.add(filme4);
        
        // Filme 5: ação blockbuster
        Filme filme5 = new Filme("Vingadores: Ultimato", "Ação", 180);
        filme5.adicionarSessao(new Sessao("19:30", 35.00, 6, 20));
        filme5.adicionarSessao(new Sessao("23:00", 38.00, 6, 15));
        filmes.add(filme5);
    }
    
    // Adiciona um novo filme ao catálogo
    public void adicionarFilme(Filme filme) throws CinemaException {
        // Primeiro valida se o filme está correto
        ValidadorFilme.validarFilme(filme);
        
        // Verifica se já existe filme com mesmo título (ignorando maiúsc/minúsc)
        if (filmes.stream().anyMatch(f -> f.getTitulo().equalsIgnoreCase(filme.getTitulo()))) {
            throw new CinemaException("Filme com este título já existe no catálogo");
        }
        
        // Se passou nas validações, adiciona à lista
        filmes.add(filme);
        salvarCatalogo(); // Salva no arquivo
    }
    
    // Busca filme pelo índice (começando em 1)
    public Filme buscarFilmePorIndice(int indice) throws CinemaException {
        if (indice < 1 || indice > filmes.size()) {
            throw new CinemaException("Índice de filme inválido");
        }
        return filmes.get(indice - 1); // -1 porque lista começa em 0
    }
    
    // Busca filme pelo título (case insensitive)
    public Filme buscarFilmePorTitulo(String titulo) throws CinemaException {
        return filmes.stream()
                .filter(f -> f.getTitulo().equalsIgnoreCase(titulo)) // Compara ignorando case
                .findFirst() // Pega o primeiro que encontrar
                .orElseThrow(() -> new CinemaException("Filme não encontrado: " + titulo));
                // Se não encontrar, lança exceção
    }
    
    // Busca todos os filmes de um determinado gênero
    public List<Filme> buscarFilmesPorGenero(String genero) {
        return filmes.stream()
                .filter(f -> f.getGenero().equalsIgnoreCase(genero)) // Filtra por gênero
                .toList(); // Converte stream para lista (Java 16+)
    }
    
    // Exibe o catálogo completo de forma formatada
    public void exibirCatalogo() {
        if (filmes.isEmpty()) {
            System.out.println("📭 Catálogo de filmes vazio!");
            return;
        }
        
        System.out.println("\n🎬 CATÁLOGO DE FILMES DISPONÍVEIS:");
        System.out.println("=".repeat(60)); // Linha de separação
        
        // Mostra cada filme numerado
        for (int i = 0; i < filmes.size(); i++) {
            Filme filme = filmes.get(i);
            // Formata bonitinho: número, título (30 chars), gênero e duração
            System.out.printf("%2d. %-30s (%s - %dmin)%n",
                i + 1,
                filme.getTitulo(),
                filme.getGenero(),
                filme.getDuracao()
            );
            System.out.println("    Sessões disponíveis: " + filme.getQuantidadeSessoes());
        }
        System.out.println("=".repeat(60));
    }
    
    // Método privado para salvar o catálogo no arquivo
    private void salvarCatalogo() {
        try {
            repository.salvarCatalogo(filmes);
        } catch (Exception e) {
            // Não lança exceção, só mostra mensagem de erro
            // Porque não queremos que o sistema pare se não conseguir salvar
            System.err.println("⚠️  Erro ao salvar catálogo: " + e.getMessage());
        }
    }
    
    // Retorna quantidade de filmes
    public int getQuantidadeFilmes() {
        return filmes.size();
    }
    
    // Retorna cópia da lista de filmes
    public List<Filme> getFilmes() {
        return new ArrayList<>(filmes); // Cópia defensiva
    }
}
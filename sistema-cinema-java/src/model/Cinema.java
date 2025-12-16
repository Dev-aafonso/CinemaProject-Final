package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa um cinema físico com suas informações
 * Contém lista de filmes em cartaz
 * É nossa "casa do cinema" com endereço, telefone, e-mail...
 */
public class Cinema implements Serializable {
    
    // Informações básicas do cinema
    private String nome;      // Ex: "Cine Estrelado"
    private String endereco;  // Ex: "Av. Principal, 123"
    private String telefone;  // Ex: "(11) 9999-8888"
    private String email;     // Ex: "contato@cineestrelado.com"
    private List<Filme> filmes; // Filmes que estão em cartaz neste cinema
    
    // Construtor simplificado - assume telefone e e-mail padrão
    public Cinema(String nome, String endereco) {
        this(nome, endereco, "(11) 9999-8888", "contato@cineestrelado.com");
    }
    
    // Construtor completo - especifica tudo
    public Cinema(String nome, String endereco, String telefone, String email) {
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
        this.filmes = new ArrayList<>(); // Começa com lista vazia
    }
    
    // Adiciona um filme à programação do cinema
    public void adicionarFilme(Filme filme) {
        // Só adiciona se ainda não tiver esse filme (evita duplicatas)
        if (!filmes.contains(filme)) {
            filmes.add(filme);
        }
    }
    
    // Remove um filme da programação
    public void removerFilme(Filme filme) {
        filmes.remove(filme);
    }
    
    // Mostra todos os filmes em cartaz de forma bonita
    public void exibirFilmesEmCartaz() {
        System.out.println("\n🎬 FILMES EM CARTAZ NO " + nome.toUpperCase());
        System.out.println("=".repeat(60));
        
        if (filmes.isEmpty()) {
            System.out.println("📭 Nenhum filme em cartaz no momento");
        } else {
            // Lista todos os filmes numerados
            for (int i = 0; i < filmes.size(); i++) {
                System.out.println((i+1) + ". 🎟️  " + filmes.get(i));
                // Usa o toString() do Filme que definimos anteriormente
            }
        }
        
        System.out.println("=".repeat(60));
        // Mostra informações de contato do cinema
        System.out.printf("📍 Endereço: %s%n", endereco);
        System.out.printf("📞 Telefone: %s%n", telefone);
        System.out.printf("📧 E-mail: %s%n", email);
    }
    
    // Processa um pagamento no cinema (delega para a forma de pagamento específica)
    public void processarPagamento(Pagar pagamento) throws Exception {
        System.out.println("\n🏧 PROCESSANDO PAGAMENTO NO CINEMA " + nome);
        pagamento.pagar(); // Chama o método pagar() da forma de pagamento escolhida
        System.out.println("💰 Pagamento processado com sucesso!");
    }
    
    // ========== GETTERS ==========
    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }
    public String getTelefone() { return telefone; }
    public String getEmail() { return email; }
    // Retorna cópia da lista para ninguém modificar a original
    public List<Filme> getFilmes() { return new ArrayList<>(filmes); }
    
    // ========== SETTERS (apenas alguns) ==========
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setEmail(String email) { this.email = email; }
    // Note: nome e endereço não tem setter - cinema não muda de nome ou lugar fácil!
}
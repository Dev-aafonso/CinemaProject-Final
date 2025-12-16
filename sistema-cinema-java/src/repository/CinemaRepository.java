package repository;

import model.Filme;
import model.Venda;
import java.util.List;

/**
 * Interface do padrão Repository para acesso a dados
 * Define o contrato para persistência do sistema
 * É nosso "contrato" com o banco de dados (que no caso são arquivos)
 */
public interface CinemaRepository {
    // Salva a lista de filmes (catálogo)
    void salvarCatalogo(List<Filme> filmes) throws Exception;

    // Carrega a lista de filmes
    List<Filme> carregarCatalogo() throws Exception;

    // Registra uma nova venda
    void registrarVenda(Venda venda) throws Exception;

    // Carrega todas as vendas
    List<Venda> carregarVendas() throws Exception;
}
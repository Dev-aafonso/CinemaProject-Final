package service;

import model.*;
import repository.CinemaRepository;
import exception.*;
import java.util.List;
import java.util.ArrayList;

/**
 * Serviço para gerenciamento de vendas
 * Contém a lógica de negócio para operações de venda
 */
public class VendaService {
    
    // O repositório é nossa conexão com o "banco de dados" (arquivos)
    private CinemaRepository repository;
    // Lista de vendas em memória (carregada do repositório)
    private List<Venda> vendas;
    
    // Construtor: recebe o repositório e carrega as vendas existentes
    public VendaService(CinemaRepository repository) throws Exception {
        this.repository = repository;
        this.vendas = repository.carregarVendas(); // Carrega do arquivo
    }
    
    // Método principal: processa uma venda completa
    public void processarVenda(Filme filme, Sessao sessao, int quantidade, 
                               Pagar formaPagamento, Cinema cinema) throws CinemaException {
        
        // Passo 1: Verifica se a sessão ainda está disponível
        // Não adianta tentar vender ingresso pra sessão que já começou!
        if (!sessao.isDisponivelParaCompra()) {
            throw new CinemaException("Sessão não está disponível para compra");
        }
        
        // Passo 2: Tenta reservar as vagas
        // É tipo "bloquear" essas cadeiras antes do pagamento
        if (!sessao.reservarVagas(quantidade)) {
            // Se não conseguiu reservar, lança exceção específica
            throw new SessaoEsgotadaException(
                "Não há vagas suficientes. Vagas disponíveis: " + sessao.getVagasDisponiveis()
            );
        }
        
        // Passo 3: Processa o pagamento
        try {
            formaPagamento.pagar(); // Delega para a forma de pagamento específica
        } catch (Exception e) {
            // SE O PAGAMENTO FALHAR: libera as vagas reservadas!
            // Muito importante isso - senão as vagas ficam bloqueadas pra sempre
            sessao.liberarVagas(quantidade);
            throw new PagamentoException("Falha no pagamento: " + e.getMessage());
        }
        
        // Passo 4: Se chegou aqui, o pagamento foi bem-sucedido!
        // Cria o objeto Venda com todos os detalhes
        Venda venda = new Venda(filme, sessao, quantidade, formaPagamento);
        
        try {
            // Salva a venda no repositório (arquivo)
            repository.registrarVenda(venda);
            vendas.add(venda); // Também adiciona na lista em memória
            
            // Atualiza o catálogo (porque a sessão mudou - tem menos vagas agora)
            // O List.of(filme) cria uma lista com apenas esse filme
            repository.salvarCatalogo(List.of(filme));
            
        } catch (Exception e) {
            // Se der erro ao salvar, lança exceção
            throw new CinemaException("Erro ao registrar venda: " + e.getMessage());
        }
    }
    
    // Calcula o total de dinheiro arrecadado
    public double calcularTotalVendas() {
        // Usa streams do Java 8+: transforma cada venda no seu valor total e soma tudo
        return vendas.stream()
                .mapToDouble(Venda::getValorTotal)  // Pega o valorTotal de cada venda
                .sum();  // Soma todos os valores
    }
    
    // Calcula o total de ingressos vendidos
    public int getTotalIngressosVendidos() {
        // Similar ao anterior, mas com quantidade de ingressos
        return vendas.stream()
                .mapToInt(Venda::getQuantidade)  // Pega a quantidade de cada venda
                .sum();  // Soma todas as quantidades
    }
    
    // Retorna todas as vendas (uma cópia para não modificar a original)
    public List<Venda> getVendas() {
        return new ArrayList<>(vendas); // Cria nova lista com os mesmos elementos
    }
}
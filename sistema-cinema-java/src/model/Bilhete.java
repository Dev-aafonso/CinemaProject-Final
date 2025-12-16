package model;

/**
 * Responsável pelo processamento de vendas de ingressos
 * Coordena a venda completa e geração de recibos
 * Pense nisso como o "funcionário da bilheteria" que atende você pessoalmente!
 */
public class Bilhete {
    
    private Cinema cinema; // Em qual cinema essa bilheteria está
    
    // Construtor: precisa saber em qual cinema está trabalhando
    public Bilhete(Cinema cinema) {
        this.cinema = cinema;
        System.out.println("🎟️ Bilheteria aberta para o cinema: " + cinema.getNome());
    }
    
    /**
     * Método principal que realiza uma venda completa
     * É tipo quando você vai no cinema e o atendente:
     * 1. Confirma o filme
     * 2. Escolhe a sessão  
     * 3. Calcula o valor
     * 4. Processa o pagamento
     * 5. Emite o ingresso/recibo
     */
    public void realizarVenda(Filme filme, Sessao sessao, int quantidade, 
                             Pagar formaPagamento) throws Exception {
        
        System.out.println("\n--- INICIANDO VENDA NA BILHETERIA ---");
        
        // Primeiro verifica se o filme está realmente em cartaz nesse cinema
        // Não adianta tentar vender filme que não está passando aqui!
        if (!cinema.getFilmes().contains(filme)) {
            throw new Exception("❌ Erro: Filme não está em cartaz neste cinema.");
        }
        
        // Calcula o total: preço da sessão x quantidade de ingressos
        double totalIngressos = sessao.getPreco() * quantidade;
        
        // Mostra um resumo bonito da compra
        System.out.println("🎬 Filme: " + filme.getTitulo());
        System.out.println("⏰ Sessão: " + sessao.getHorario() + " - Sala " + sessao.getSala());
        System.out.println("🎫 Ingressos (" + quantidade + "x R$" + 
                          String.format("%.2f", sessao.getPreco()) + "): R$" + 
                          String.format("%.2f", totalIngressos));
        
        System.out.println(">>> VALOR TOTAL DA COMPRA: R$" + String.format("%.2f", totalIngressos));
        
        // Delega o processamento do pagamento para o cinema
        // É como se o funcionário da bilheteria passasse você para o caixa
        cinema.processarPagamento(formaPagamento);
        
        // Cria o objeto Venda (registro permanente da transação)
        Venda venda = new Venda(filme, sessao, quantidade, formaPagamento);
        venda.exibirRecibo(); // Mostra o recibo bonitinho
        
        System.out.println("--- VENDA CONCLUÍDA COM SUCESSO ---");
        System.out.println("✅ " + quantidade + " ingresso(s) reservado(s) para " +
                filme.getTitulo() + " às " + sessao.getHorario());
    }
}
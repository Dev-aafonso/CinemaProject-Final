package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa uma venda realizada no sistema
 * Contém todos os dados para histórico e relatórios
 */
public class Venda implements Serializable {
    
    private LocalDateTime dataHora;
    private Filme filme;
    private Sessao sessao;
    private int quantidade;
    private double valorTotal;
    private String formaPagamento;
    private String codigoVenda;
    
    public Venda(Filme filme, Sessao sessao, int quantidade, Pagar formaPagamento) {
        this.dataHora = LocalDateTime.now();
        this.filme = filme;
        this.sessao = sessao;
        this.quantidade = quantidade;
        this.valorTotal = sessao.getPreco() * quantidade;
        this.formaPagamento = formaPagamento.getClass().getSimpleName();
        this.codigoVenda = gerarCodigoVenda();
    }
    
    private String gerarCodigoVenda() {
        return "CINE" + System.currentTimeMillis() + 
               String.format("%04d", (int)(Math.random() * 10000));
    }
    
    public void exibirRecibo() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("            🎟️  RECIBO DE COMPRA 🎟️");
        System.out.println("=".repeat(50));
        
        System.out.println("Código: " + codigoVenda);
        System.out.println("Data: " + dataHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        System.out.println("=".repeat(50));
        
        System.out.println("🎬 FILME: " + filme.getTitulo());
        System.out.println("⏰ SESSÃO: " + sessao.getHorario() + " - Sala " + sessao.getSala());
        System.out.println("🎫 INGRESSOS: " + quantidade + "x R$" + 
                          String.format("%.2f", sessao.getPreco()));
        System.out.println("💳 FORMA DE PAGAMENTO: " + formaPagamento);
        
        System.out.println("-".repeat(50));
        System.out.printf("TOTAL: R$ %.2f%n", valorTotal);
        
        System.out.println("=".repeat(50));
        System.out.println("✨ OBRIGADO PELA PREFERÊNCIA! ✨");
        System.out.println("📱 Apresente este código na entrada do cinema");
        System.out.println("=".repeat(50));
    }
    
    // Getters
    public LocalDateTime getDataHora() { return dataHora; }
    public Filme getFilme() { return filme; }
    public Sessao getSessao() { return sessao; }
    public int getQuantidade() { return quantidade; }
    public double getValorTotal() { return valorTotal; }
    public String getFormaPagamento() { return formaPagamento; }
    public String getCodigoVenda() { return codigoVenda; }
    
    @Override
    public String toString() {
        return String.format("%s - %s (%d ingressos) - R$ %.2f - %s",
            dataHora.format(DateTimeFormatter.ofPattern("dd/MM HH:mm")),
            filme.getTitulo(),
            quantidade,
            valorTotal,
            formaPagamento);
    }
}
package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Implementação de pagamento via PIX
 * Simula o processamento de transação PIX
 */
public class Pix implements Pagar {
    
    // Olha só, essas são as informações que precisamos para um PIX:
    private double valor;           // Quanto vai pagar
    private String chavePix;        // CPF, email, telefone... a chave!
    private String nomeBeneficiario; // Quem vai receber o dinheiro
    private String codigoTransacao; // Um código único para essa transação
    
    // Construtor simplificado - se só passar valor e chave, assume que é pro cinema
    public Pix(double valor, String chavePix) {
        this(valor, chavePix, "Cinema Estrelado"); // Cinema é o beneficiário padrão
    }
    
    // Construtor completo - para quando quiser especificar tudo
    public Pix(double valor, String chavePix, String nomeBeneficiario) {
        this.valor = valor;
        this.chavePix = chavePix;
        this.nomeBeneficiario = nomeBeneficiario;
        this.codigoTransacao = gerarCodigoTransacao(); // Gera um código único
    }
    
    // Método privado que cria um código de transação único
    // Usa o timestamp atual + um número aleatório - quase impossível repetir!
    private String gerarCodigoTransacao() {
        return "PIX" + System.currentTimeMillis() + (int)(Math.random() * 1000);
    }
    
    @Override
    public void pagar() throws Exception {
        // Aqui começa a mágica! Vamos processar o pagamento PIX
        
        System.out.println("=".repeat(40)); // Linha decorativa
        System.out.println("📲 PROCESSANDO PAGAMENTO PIX"); // Emoji pra ficar bonito!
        System.out.println("=".repeat(40));
        
        // Primeiro, verificamos se a chave PIX é válida
        // Não podemos aceitar chave vazia, né?
        if (chavePix == null || chavePix.trim().isEmpty()) {
            throw new Exception("❌ Chave PIX inválida"); // Emoji de erro!
        }
        
        // Mostra todos os dados da transação de forma organizada
        System.out.println("📋 Dados da transação PIX:");
        System.out.printf(" - Valor: R$ %.2f%n", valor);        // Formata com 2 casas decimais
        System.out.printf(" - Chave PIX: %s%n", chavePix);
        System.out.printf(" - Beneficiário: %s%n", nomeBeneficiario);
        System.out.printf(" - Código: %s%n", codigoTransacao);
        System.out.printf(" - Data/Hora: %s%n", 
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        
        // Aqui é a parte mais legal: simula um QR Code!
        System.out.println("\n🎯 QR CODE GERADO (Simulado):");
        System.out.println("┌─────────────────────────────┐");
        System.out.println("│   ███████████████████████   │");
        System.out.println("│   ██  ████  ██  ██  ████   │");
        System.out.println("│   ██      ██    ██  ██      │");
        System.out.println("│   ██  ██    ████    ██  ██  │");
        System.out.println("│   ██      ████  ██      ██  │");
        System.out.println("│   ███████████████████████   │");
        System.out.println("└─────────────────────────────┘");
        // Isso aqui é arte ASCII! Parece um QR Code de verdade no terminal
        
        System.out.println("\n⏳ Aguardando confirmação...");
        
        try {
            // Simula a espera pela confirmação do banco
            // Mostra uma animação de "carregando"
            for (int i = 0; i < 5; i++) {
                System.out.print("⏳ "); // Emoji de relógio de areia
                Thread.sleep(600);      // Espera 600ms entre cada ponto
            }
            System.out.println();
            
            // Aqui tem uma simulação interessante: 95% de chance de sucesso
            // 5% de chance de dar erro (pra simular a vida real)
            if (Math.random() > 0.05) {
                System.out.println("✅ PIX CONFIRMADO COM SUCESSO!");
                System.out.println("💰 Valor creditado instantaneamente");
            } else {
                // Nos 5% que falham, lança uma exceção
                throw new Exception("❌ PIX não confirmado - tempo esgotado");
            }
            
        } catch (InterruptedException e) {
            // Se alguém interromper o processo (raro, mas pode acontecer)
            Thread.currentThread().interrupt(); // Restaura o estado de interrupção
            throw new Exception("❌ Processamento PIX interrompido");
        }
        
        System.out.println("=".repeat(40)); // Fecha bonitinho
    }
    
    // Getters - métodos para outras classes acessarem os dados
    // Mas note: não temos setters! Depois de criado o PIX, não muda mais
    public double getValor() { return valor; }
    public String getChavePix() { return chavePix; }
    public String getNomeBeneficiario() { return nomeBeneficiario; }
    public String getCodigoTransacao() { return codigoTransacao; }
}
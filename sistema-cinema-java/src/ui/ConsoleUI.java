package ui;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Classe utilitária para interface de console
 * Centraliza operações de entrada/saída e formatação
 * É nossa "atendente virtual" que conversa com o usuário
 */
public class ConsoleUI {
    
    // Scanner único para todo o sistema (padrão Singleton)
    private static final Scanner scanner = new Scanner(System.in);
    
    // Construtor privado - não pode instanciar essa classe
    // É uma classe utilitária com apenas métodos estáticos
    private ConsoleUI() {}
    
    // Tenta limpar a tela do console (funciona na maioria dos sistemas)
    public static void limparTela() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                // Windows: usa comando "cls"
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // Linux/Mac: usa códigos ANSI
                System.out.print("\033[H\033[2J"); // Move cursor e limpa tela
                System.out.flush(); // Garante que tudo foi impresso
            }
        } catch (Exception e) {
            // Se der erro, faz o "gambiarra mode": imprime 50 linhas em branco!
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
    
    // Mostra um cabeçalho bonito com o título centralizado
    public static void mostrarCabecalho(String titulo) {
        int largura = 50; // Largura fixa do cabeçalho
        int espacos = (largura - titulo.length() - 2) / 2; // Calcula espaços para centralizar
        
        System.out.println("╔" + "═".repeat(largura - 2) + "╗"); // Topo da caixa
        System.out.println("║" + " ".repeat(espacos) + "✨ " + titulo + " ✨" + 
                          " ".repeat(largura - titulo.length() - espacos - 4) + "║");
        // Centraliza o título com emojis de brilho! ✨
        System.out.println("╚" + "═".repeat(largura - 2) + "╝"); // Base da caixa
    }
    
    // Mostra mensagens formatadas com emojis de acordo com o tipo
    public static void mostrarMensagem(String mensagem, String tipo) {
        String icone = "";
        // Switch expression (Java 14+) - bem mais limpo que if/else!
        switch (tipo.toUpperCase()) {
            case "SUCESSO" -> icone = "✅";
            case "ERRO" -> icone = "❌";
            case "ALERTA" -> icone = "⚠️";
            case "INFO" -> icone = "ℹ️";
            case "PERGUNTA" -> icone = "❓";
        }
        System.out.println(icone + " " + mensagem);
    }
    
    // Lê um número inteiro dentro de um intervalo
    public static int lerInteiro(String mensagem, int min, int max) {
        while (true) { // Loop até o usuário digitar um valor válido
            try {
                System.out.print("👉 " + mensagem); // Emoji de mão apontando
                int valor = scanner.nextInt();
                scanner.nextLine(); // Consome a quebra de linha que o nextInt() deixa
                
                if (valor >= min && valor <= max) {
                    return valor; // Valor válido, retorna
                }
                mostrarMensagem(
                    String.format("Valor fora do intervalo permitido [%d-%d]", min, max),
                    "ERRO"
                );
            } catch (InputMismatchException e) {
                // Se o usuário digitar texto em vez de número
                mostrarMensagem("Por favor, digite um número válido", "ERRO");
                scanner.nextLine(); // Limpa o buffer do scanner
            }
        }
    }
    
    // Similar ao lerInteiro, mas para números decimais
    public static double lerDouble(String mensagem, double min, double max) {
        while (true) {
            try {
                System.out.print("👉 " + mensagem);
                double valor = scanner.nextDouble();
                scanner.nextLine(); // Consome quebra de linha
                
                if (valor >= min && valor <= max) {
                    return valor;
                }
                mostrarMensagem(
                    String.format("Valor fora do intervalo permitido [%.2f-%.2f]", min, max),
                    "ERRO"
                );
            } catch (InputMismatchException e) {
                mostrarMensagem("Por favor, digite um valor numérico válido", "ERRO");
                scanner.nextLine();
            }
        }
    }
    
    // Lê uma string do usuário
    public static String lerString(String mensagem, boolean obrigatorio) {
        while (true) {
            System.out.print("👉 " + mensagem);
            String entrada = scanner.nextLine().trim(); // Remove espaços extras
            
            if (!obrigatorio || !entrada.isEmpty()) {
                return entrada; // Retorna se não for obrigatório ou se não estiver vazio
            }
            mostrarMensagem("Este campo é obrigatório!", "ERRO");
        }
    }
    
    // Pergunta Sim/Não para o usuário
    public static boolean confirmar(String mensagem) {
        System.out.print("👉 " + mensagem + " (S/N): ");
        String resposta = scanner.nextLine().trim().toUpperCase();
        return resposta.equals("S") || resposta.equals("SIM"); // Aceita "S" ou "SIM"
    }
    
    // Pausa a execução até o usuário pressionar Enter
    public static void pressioneParaContinuar() {
        System.out.println("\n⏎ Pressione Enter para continuar...");
        scanner.nextLine();
    }
    
    // Mostra um menu completo com título e opções
    public static void mostrarMenu(String titulo, String[] opcoes) {
        limparTela(); // Limpa a tela antes de mostrar o menu
        mostrarCabecalho(titulo);
        
        // Mostra cada opção numerada
        for (int i = 0; i < opcoes.length; i++) {
            System.out.printf("%2d. %s%n", i + 1, opcoes[i]);
        }
        
        System.out.println(" 0. Voltar/Sair"); // Opção padrão para sair
        System.out.println("─".repeat(50)); // Linha separadora
    }
}
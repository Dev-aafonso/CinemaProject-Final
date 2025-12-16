package util;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Sistema de logging para registro de atividades
 * Registra em console e arquivo simultaneamente
 * É nosso "diário de bordo" do sistema!
 */
public class LoggerCinema {
    
    // Arquivo onde os logs serão salvos
    private static final String LOG_FILE = "data/cinema.log";
    // Formatador de data/hora para os logs
    private static final DateTimeFormatter dtf = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    // Construtor privado - classe utilitária não deve ser instanciada
    private LoggerCinema() {}
    
    // Método principal de log - registra uma mensagem com nível
    public static void log(String mensagem, String nivel) {
        // Formata a mensagem: [DATA] [NIVEL] mensagem
        String registro = String.format("[%s] [%s] %s",
            LocalDateTime.now().format(dtf),
            nivel.toUpperCase(),
            mensagem);
        
        System.out.println(registro); // Mostra no console
        
        // Tenta salvar no arquivo
        try (FileWriter fw = new FileWriter(LOG_FILE, true);  // true = append (adiciona ao final)
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(registro);
        } catch (IOException e) {
            System.err.println(" Erro ao escrever no log: " + e.getMessage());
        }
    }
    
    // Métodos conveniência para diferentes níveis de log
    public static void info(String mensagem) {
        log(mensagem, "INFO"); // Informações normais
    }
    
    public static void erro(String mensagem) {
        log(mensagem, "ERRO"); // Erros que ocorrem
    }
    
    public static void warn(String mensagem) {
        log(mensagem, "WARN"); // Avisos (algo não ideal, mas não erro)
    }
    
    public static void debug(String mensagem) {
        log(mensagem, "DEBUG"); // Informações de debug (mais detalhadas)
    }
    
    // Exibe os últimos logs do arquivo
    public static void exibirLogs() {
        File file = new File(LOG_FILE);
        if (!file.exists()) {
            System.out.println("📭 Arquivo de log não encontrado");
            return;
        }
        
        System.out.println("\n📋 ÚLTIMOS REGISTROS DO LOG:");
        System.out.println("=".repeat(80));
        
        try (BufferedReader br = new BufferedReader(new FileReader(LOG_FILE))) {
            String linha;
            List<String> ultimasLinhas = new ArrayList<>();
            
            // Lê todas as linhas, mantendo só as últimas 50
            while ((linha = br.readLine()) != null) {
                ultimasLinhas.add(linha);
                if (ultimasLinhas.size() > 50) {
                    ultimasLinhas.remove(0); // Remove a mais antiga
                }
            }
            
            // Mostra apenas as últimas 20 linhas (ou menos se tiver menos)
            int inicio = Math.max(0, ultimasLinhas.size() - 20);
            for (int i = inicio; i < ultimasLinhas.size(); i++) {
                System.out.println(ultimasLinhas.get(i));
            }
            
        } catch (IOException e) {
            System.err.println(" Erro ao ler arquivo de log: " + e.getMessage());
        }
        
        System.out.println("=".repeat(80));
    }
}
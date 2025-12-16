// Main.java
/**
 * Ponto de entrada principal do Sistema de Cinema
 * É a porta de entrada do nosso programa!
 */
public class Main {
    public static void main(String[] args) {
        try {
            // Verificar se o diretório data existe
            // Se não existir, cria (importante para primeira execução)
            java.io.File dataDir = new java.io.File("data");
            if (!dataDir.exists()) {
                dataDir.mkdirs(); // Cria diretório e subdiretórios se necessário
                System.out.println("📁 Diretório 'data' criado para armazenamento");
            }
            
            // Banner bonito de abertura
            System.out.println("╔══════════════════════════════════════════╗");
            System.out.println("║           🎬 SISTEMA CINEMAX 🎬         ║");
            System.out.println("║              Versão Terminal             ║");
            System.out.println("╚══════════════════════════════════════════╝");
            
            // Cria e inicia o sistema principal
            main.SistemaCinema sistema = new main.SistemaCinema();
            sistema.iniciar();
            
        } catch (Exception e) {
            // Se der erro logo no início, mostra mensagem de erro fatal
            System.err.println("❌ ERRO FATAL NO SISTEMA: " + e.getMessage());
            System.err.println("⚠️  Verifique se tem permissão para criar arquivos");
        }
    }
}
package ui;

import java.util.ArrayList;
import java.util.List;

/**
 * Builder para criação dinâmica de menus
 * Implementa o padrão Builder para interface fluente
 * É como um "LEGO de menus" - você monta o menu que quiser!
 */
public class MenuBuilder {
    
    private String titulo;
    private List<String> opcoes = new ArrayList<>();
    private List<Runnable> acoes = new ArrayList<>();
    // Runnable é uma interface funcional que representa uma ação sem parâmetros
    
    // Define o título do menu (método retorna o próprio builder - padrão fluent)
    public MenuBuilder comTitulo(String titulo) {
        this.titulo = titulo;
        return this; // Retorna this para encadear chamadas
    }
    
    // Adiciona uma opção ao menu com sua ação correspondente
    public MenuBuilder comOpcao(String descricao, Runnable acao) {
        this.opcoes.add(descricao);
        this.acoes.add(acao);
        return this; // Retorna this para encadear
    }
    
    // Executa o menu - mostra e processa as escolhas do usuário
    public void executar() {
        while (true) { // Loop principal do menu
            ConsoleUI.limparTela();
            ConsoleUI.mostrarCabecalho(titulo);
            
            // Mostra todas as opções
            for (int i = 0; i < opcoes.size(); i++) {
                System.out.printf("%2d. %s%n", i + 1, opcoes.get(i));
            }
            System.out.println(" 0. Voltar"); // Opção para sair
            System.out.println("─".repeat(50));
            
            // Pede a escolha do usuário
            int escolha = ConsoleUI.lerInteiro("Escolha uma opção: ", 0, opcoes.size());
            
            if (escolha == 0) {
                break; // Sai do loop (volta ao menu anterior)
            }
            
            try {
                // Executa a ação correspondente à opção escolhida
                acoes.get(escolha - 1).run(); // -1 porque lista começa em 0
            } catch (Exception e) {
                // Se der erro na execução, mostra mensagem e continua
                ConsoleUI.mostrarMensagem("Erro: " + e.getMessage(), "ERRO");
                ConsoleUI.pressioneParaContinuar();
            }
        }
    }
}
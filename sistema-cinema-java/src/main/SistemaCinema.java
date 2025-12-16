package main;

// Importações organizadas por pacote
import model.*;
import service.*;
import repository.*;
import ui.*;
import util.*;
import validation.*;
import exception.*;
import java.util.Scanner;
import java.util.List;

/**
 * Sistema principal do cinema que coordena todos os componentes
 */
public class SistemaCinema {
    
    // Componentes principais do sistema
    private Scanner scanner;              // Para ler entrada do usuário
    private Cinema cinema;                // Representa o cinema físico
    private CatalogoService catalogoService;  // Gerencia catálogo de filmes
    private VendaService vendaService;        // Processa vendas de ingressos
    private CinemaRepository repository;      // Cuida da persistência em arquivos
    
    /**
     * Método principal que inicia o sistema
     * Primeiro inicializa tudo, depois entra no menu principal
     */
    public void iniciar() {
        scanner = new Scanner(System.in);
        try {
            inicializarSistema();     // Passo 1: Configura tudo
            exibirMenuPrincipal();    // Passo 2: Inicia loop do menu
        } catch (Exception e) {
            System.err.println("❌ Erro ao iniciar sistema: " + e.getMessage());
        } finally {
            scanner.close(); // Importante: sempre fechar o scanner
        }
    }
    
    /**
     * Inicializa todos os componentes do sistema
     * É como "abrir o cinema" - prepara tudo para funcionar
     */
    private void inicializarSistema() throws Exception {
        // Começa registrando no log
        LoggerCinema.info("Inicializando sistema de cinema");
        
        // 1. Configura repositório (nosso "banco de dados" em arquivos)
        repository = new ArquivoCinemaRepository();
        
        // 2. Inicializa serviços (nossa "lógica de negócio")
        catalogoService = new CatalogoService(repository);
        vendaService = new VendaService(repository);
        
        // 3. Cria o cinema físico
        cinema = new Cinema("Cine Estrelado", "Avenida Principal, 123");
        
        // 4. Adiciona todos os filmes do catálogo ao cinema
        for (Filme filme : catalogoService.getFilmes()) {
            cinema.adicionarFilme(filme);
        }
        
        // Mostra status inicial para o usuário
        System.out.println("\n✅ Sistema inicializado com sucesso!");
        System.out.println("🎬 Cinema: " + cinema.getNome());
        System.out.println("📊 Total de filmes: " + catalogoService.getQuantidadeFilmes());
        System.out.println("💰 Vendas registradas: " + vendaService.getTotalIngressosVendidos());
        System.out.println("💵 Total arrecadado: R$ " + 
                          String.format("%.2f", vendaService.calcularTotalVendas()));
        
        // Registra no log que tudo foi inicializado
        LoggerCinema.info("Sistema inicializado - " + catalogoService.getQuantidadeFilmes() + 
                         " filmes carregados");
        
        pressioneParaContinuar();
    }
    
    /**
     * Menu principal - fica em loop até o usuário escolher sair
     * Mostra todas as opções disponíveis e direciona para o método correto
     */
    private void exibirMenuPrincipal() {
        while (true) {
            ConsoleUI.limparTela();
            ConsoleUI.mostrarCabecalho("MENU PRINCIPAL");
            
            // Todas as opções disponíveis no sistema
            String[] opcoes = {
                "📚 Ver catálogo completo de filmes",
                "🎬 Ver filmes em cartaz no cinema",
                "🛒 Comprar ingressos",          // Fluxo principal
                "🔍 Buscar filme por título",
                "🎞️ Filtrar por gênero",
                "💰 Testar formas de pagamento",
                "📊 Estatísticas do sistema",
                "➕ Adicionar novo filme (admin)",
                "📋 Histórico de vendas",
                "📝 Ver logs do sistema",
                "🚪 Sair do sistema"
            };
            
            // Mostra cada opção numerada
            for (int i = 0; i < opcoes.length; i++) {
                System.out.printf("%2d. %s%n", i + 1, opcoes[i]);
            }
            System.out.println("─".repeat(50)); // Linha separadora
            
            // Pede ao usuário para escolher uma opção
            int opcao = ConsoleUI.lerInteiro("Escolha uma opção (1-" + opcoes.length + "): ", 
                                           1, opcoes.length);
            
            // Executa a opção escolhida
            switch (opcao) {
                case 1: verCatalogoCompleto(); break;
                case 2: verFilmesCartaz(); break;
                case 3: comprarIngressos(); break; // Método mais importante
                case 4: buscarFilmePorTitulo(); break;
                case 5: filtrarPorGenero(); break;
                case 6: testarPagamentos(); break;
                case 7: mostrarEstatisticas(); break;
                case 8: adicionarNovoFilme(); break;
                case 9: mostrarHistoricoVendas(); break;
                case 10: mostrarLogs(); break;
                case 11: // Opção para sair
                    System.out.println("\n✨ Obrigado por usar nosso sistema! Até logo! 👋");
                    LoggerCinema.info("Sistema finalizado pelo usuário");
                    return; // Sai do método (e do loop)
            }
        }
    }
    
    /**
     * Método principal - guia o usuário através da compra de ingressos
     * Sequência de 7 passos para uma compra completa
     */
    private void comprarIngressos() {
        try {
            ConsoleUI.limparTela();
            ConsoleUI.mostrarCabecalho("COMPRAR INGRESSOS");
            
            // PASSO 1: Mostra catálogo e pede para escolher filme
            catalogoService.exibirCatalogo();
            
            // Verifica se tem filmes disponíveis
            if (catalogoService.getQuantidadeFilmes() == 0) {
                ConsoleUI.mostrarMensagem("Nenhum filme disponível para venda!", "ALERTA");
                pressioneParaContinuar();
                return;
            }
            
            // Usuário escolhe o filme pelo número
            int escolhaFilme = ConsoleUI.lerInteiro(
                "Escolha o número do filme (1-" + catalogoService.getQuantidadeFilmes() + "): ", 
                1, catalogoService.getQuantidadeFilmes()
            );
            Filme filmeSelecionado = catalogoService.buscarFilmePorIndice(escolhaFilme);
            
            // PASSO 2: Mostra sessões do filme escolhido
            filmeSelecionado.exibirSessoes();
            List<Sessao> sessoesDisponiveis = filmeSelecionado.getSessoesDisponiveis();
            
            // Verifica se tem sessões disponíveis
            if (sessoesDisponiveis.isEmpty()) {
                ConsoleUI.mostrarMensagem("Não há sessões disponíveis para este filme!", "ALERTA");
                pressioneParaContinuar();
                return;
            }
            
            // Usuário escolhe a sessão
            int escolhaSessao = ConsoleUI.lerInteiro(
                "Escolha o número da sessão (1-" + sessoesDisponiveis.size() + "): ",
                1, sessoesDisponiveis.size()
            );
            Sessao sessaoSelecionada = sessoesDisponiveis.get(escolhaSessao - 1);
            
            // PASSO 3: Pede quantidade de ingressos
            int quantidade = ConsoleUI.lerInteiro("Quantidade de ingressos (1-10): ", 1, 10);
            
            // PASSO 4: Calcula total e mostra resumo
            double valorTotal = sessaoSelecionada.getPreco() * quantidade;
            System.out.println("\n" + "═".repeat(50));
            System.out.println("           📋 RESUMO DA COMPRA");
            System.out.println("═".repeat(50));
            System.out.println("🎬 Filme: " + filmeSelecionado.getTitulo());
            System.out.println("⏰ Sessão: " + sessaoSelecionada.getHorario() + 
                             " - Sala " + sessaoSelecionada.getSala());
            System.out.println("🎫 Ingressos: " + quantidade + 
                             " x R$ " + String.format("%.2f", sessaoSelecionada.getPreco()));
            System.out.println("💰 Total: R$ " + String.format("%.2f", valorTotal));
            System.out.println("═".repeat(50));
            
            // Pede confirmação antes de continuar
            if (!ConsoleUI.confirmar("Confirmar compra?")) {
                ConsoleUI.mostrarMensagem("Compra cancelada pelo usuário.", "INFO");
                pressioneParaContinuar();
                return;
            }
            
            // PASSO 5: Escolha da forma de pagamento
            System.out.println("\n" + "═".repeat(50));
            System.out.println("           💳 FORMA DE PAGAMENTO");
            System.out.println("═".repeat(50));
            System.out.println("1. 💳 Cartão de Crédito");
            System.out.println("2. 📲 PIX");
            System.out.println("3. 💵 Dinheiro (na bilheteria)");
            
            int formaPagamento = ConsoleUI.lerInteiro("Escolha (1-3): ", 1, 3);
            
            Pagar pagamento; // Interface comum para todos os pagamentos
            
            // Cria o objeto de pagamento conforme a escolha
            switch (formaPagamento) {
                case 1: // Cartão de crédito
                    System.out.println("\n💳 DADOS DO CARTÃO");
                    System.out.println("═".repeat(50));
                    String numeroCartao = ConsoleUI.lerString("Número do cartão (16 dígitos): ", true);
                    String nomeTitular = ConsoleUI.lerString("Nome do titular: ", true);
                    String dataValidade = ConsoleUI.lerString("Data de validade (MM/AA): ", true);
                    String cvv = ConsoleUI.lerString("CVV (3 dígitos): ", true);
                    
                    pagamento = new CartaoCredito(valorTotal, numeroCartao, 
                                                 nomeTitular, dataValidade, cvv);
                    break;
                    
                case 2: // PIX
                    System.out.println("\n📲 DADOS PIX");
                    System.out.println("═".repeat(50));
                    String chavePix = ConsoleUI.lerString("Chave PIX (CPF/Email/Telefone): ", true);
                    String nomeBeneficiario = ConsoleUI.lerString("Nome do beneficiário: ", true);
                    
                    pagamento = new Pix(valorTotal, chavePix, nomeBeneficiario);
                    break;
                    
                case 3: // Dinheiro (usa classe anônima - não precisa de classe separada)
                    pagamento = new Pagar() {
                        @Override
                        public void pagar() throws Exception {
                            System.out.println("\n💵 PAGAMENTO EM DINHEIRO");
                            System.out.println("═".repeat(40));
                            System.out.println("💰 Valor a pagar: R$ " + 
                                            String.format("%.2f", valorTotal));
                            System.out.println("📌 Dirija-se à bilheteria para pagar");
                            System.out.println("✅ Ingressos reservados por 30 minutos");
                        }
                    };
                    break;
                    
                default:
                    throw new IllegalArgumentException("Forma de pagamento inválida");
            }
            
            // PASSO 6: Processa a venda (delega para o VendaService)
            vendaService.processarVenda(filmeSelecionado, sessaoSelecionada, 
                                       quantidade, pagamento, cinema);
            
            // PASSO 7: Mostra recibo da venda recém-criada
            List<Venda> vendas = vendaService.getVendas();
            if (!vendas.isEmpty()) {
                vendas.get(vendas.size() - 1).exibirRecibo();
            }
            
            // Registra a venda no log
            LoggerCinema.info("Venda realizada: " + filmeSelecionado.getTitulo() + 
                            " - " + quantidade + " ingressos - R$ " + valorTotal);
            
        } catch (CinemaException e) {
            // Erros específicos do sistema (sessão lotada, filme não encontrado, etc.)
            ConsoleUI.mostrarMensagem("Erro na compra: " + e.getMessage(), "ERRO");
            LoggerCinema.erro("Erro na compra: " + e.getMessage());
        } catch (Exception e) {
            // Erros inesperados
            ConsoleUI.mostrarMensagem("Erro inesperado: " + e.getMessage(), "ERRO");
            LoggerCinema.erro("Erro inesperado na compra: " + e.getMessage());
        }
        
        pressioneParaContinuar();
    }
    
    /**
     * Busca um filme pelo título (ignorando maiúsculas/minúsculas)
     */
    private void buscarFilmePorTitulo() {
        ConsoleUI.limparTela();
        ConsoleUI.mostrarCabecalho("BUSCAR FILME");
        
        try {
            // Pede o título para buscar
            String titulo = ConsoleUI.lerString("Digite o título do filme: ", true);
            
            // Busca no catálogo
            Filme filme = catalogoService.buscarFilmePorTitulo(titulo);
            
            // Mostra todos os detalhes do filme encontrado
            System.out.println("\n" + "═".repeat(50));
            System.out.println("🎬 FILME ENCONTRADO:");
            System.out.println("═".repeat(50));
            System.out.println("Título: " + filme.getTitulo());
            System.out.println("Gênero: " + filme.getGenero());
            System.out.println("Duração: " + filme.getDuracao() + " minutos");
            System.out.println("Diretor: " + filme.getDiretor());
            System.out.println("Classificação: " + filme.getClassificacao());
            System.out.println("Sessões disponíveis: " + filme.getQuantidadeSessoes());
            System.out.println("Preço médio: R$ " + String.format("%.2f", filme.getPrecoMedio()));
            
            // Mostra as sessões disponíveis para esse filme
            filme.exibirSessoes();
            
        } catch (CinemaException e) {
            ConsoleUI.mostrarMensagem(e.getMessage(), "ERRO");
        }
        
        pressioneParaContinuar();
    }
    
    /**
     * Filtra filmes por gênero
     * Mostra menu de gêneros e lista os filmes correspondentes
     */
    private void filtrarPorGenero() {
        ConsoleUI.limparTela();
        ConsoleUI.mostrarCabecalho("FILTRAR POR GÊNERO");
        
        // Menu de gêneros disponíveis
        System.out.println("\n🎭 GÊNEROS DISPONÍVEIS:");
        System.out.println("═".repeat(30));
        System.out.println("1. Ação");
        System.out.println("2. Romance");
        System.out.println("3. Animação");
        System.out.println("4. Todos os gêneros");
        System.out.println("═".repeat(30));
        
        // Usuário escolhe o gênero
        int escolha = ConsoleUI.lerInteiro("Escolha um gênero (1-4): ", 1, 4);
        
        String genero;
        switch (escolha) {
            case 1: genero = "Ação"; break;
            case 2: genero = "Romance"; break;
            case 3: genero = "Animação"; break;
            default: genero = ""; // Vazio significa "todos os gêneros"
        }
        
        // Busca filmes conforme o gênero escolhido
        List<Filme> filmesFiltrados;
        if (genero.isEmpty()) {
            filmesFiltrados = catalogoService.getFilmes(); // Todos os filmes
        } else {
            filmesFiltrados = catalogoService.buscarFilmesPorGenero(genero);
        }
        
        // Mostra os resultados
        System.out.println("\n🎬 FILMES " + 
                         (genero.isEmpty() ? "DISponíveis" : "DE " + genero.toUpperCase()));
        System.out.println("═".repeat(60));
        
        if (filmesFiltrados.isEmpty()) {
            ConsoleUI.mostrarMensagem("Nenhum filme encontrado!", "INFO");
        } else {
            // Lista cada filme com suas informações básicas
            for (int i = 0; i < filmesFiltrados.size(); i++) {
                Filme filme = filmesFiltrados.get(i);
                System.out.printf("%2d. %-30s (%dmin) - %d sessões%n",
                    i + 1,
                    filme.getTitulo(),
                    filme.getDuracao(),
                    filme.getQuantidadeSessoes()
                );
            }
        }
        
        pressioneParaContinuar();
    }
    
    /**
     * Modo de teste para formas de pagamento
     * Permite testar PIX e cartão sem fazer uma compra real
     */
    private void testarPagamentos() {
        ConsoleUI.limparTela();
        ConsoleUI.mostrarCabecalho("TESTAR PAGAMENTOS");
        
        System.out.println("Este modo permite testar as formas de pagamento");
        System.out.println("sem realizar uma compra real.\n");
        
        String[] opcoes = {
            "Testar Cartão de Crédito",
            "Testar PIX",
            "Voltar"
        };
        
        // Mostra opções de teste
        for (int i = 0; i < opcoes.length; i++) {
            System.out.printf("%2d. %s%n", i + 1, opcoes[i]);
        }
        System.out.println("─".repeat(50));
        
        // Usuário escolhe qual teste fazer
        int escolha = ConsoleUI.lerInteiro("Escolha (1-3): ", 1, 3);
        
        try {
            switch (escolha) {
                case 1: testarCartaoCredito(); break;
                case 2: testarPix(); break;
                case 3: return; // Volta ao menu principal
            }
        } catch (Exception e) {
            ConsoleUI.mostrarMensagem("Erro no teste: " + e.getMessage(), "ERRO");
        }
        
        pressioneParaContinuar();
    }
    
    /**
     * Teste específico para cartão de crédito
     */
    private void testarCartaoCredito() throws Exception {
        ConsoleUI.limparTela();
        ConsoleUI.mostrarCabecalho("TESTE CARTÃO DE CRÉDITO");
        
        // Pede valor para testar
        double valor = ConsoleUI.lerDouble("Valor para testar: R$ ", 0.01, 1000.0);
        
        // Cria pagamento com cartão de teste
        Pagar cartao = new CartaoCredito(valor, "4111111111111111", 
                                        "TITULAR TESTE", "12/30", "123");
        cartao.pagar(); // Executa o pagamento (simulação)
        
        ConsoleUI.mostrarMensagem("Teste de cartão concluído com sucesso!", "SUCESSO");
        LoggerCinema.info("Teste de cartão realizado - Valor: R$ " + valor);
    }
    
    /**
     * Teste específico para PIX
     */
    private void testarPix() throws Exception {
        ConsoleUI.limparTela();
        ConsoleUI.mostrarCabecalho("TESTE PIX");
        
        // Pede valor e chave PIX para teste
        double valor = ConsoleUI.lerDouble("Valor para testar: R$ ", 0.01, 1000.0);
        String chave = ConsoleUI.lerString("Chave PIX para teste: ", true);
        
        // Cria pagamento PIX
        Pagar pix = new Pix(valor, chave, "CINEMA TESTE");
        pix.pagar(); // Executa o pagamento (com QR Code simulado)
        
        ConsoleUI.mostrarMensagem("Teste PIX concluído com sucesso!", "SUCESSO");
        LoggerCinema.info("Teste PIX realizado - Valor: R$ " + valor + " - Chave: " + chave);
    }
    
    /**
     * Mostra estatísticas do sistema
     * Informações do cinema + dados de vendas
     */
    private void mostrarEstatisticas() {
        ConsoleUI.limparTela();
        ConsoleUI.mostrarCabecalho("ESTATÍSTICAS DO SISTEMA");
        
        // Informações básicas do cinema
        System.out.println("\n🏢 INFORMAÇÕES DO CINEMA:");
        System.out.println("═".repeat(40));
        System.out.println("Nome: " + cinema.getNome());
        System.out.println("Endereço: " + cinema.getEndereco());
        System.out.println("Telefone: " + cinema.getTelefone());
        System.out.println("E-mail: " + cinema.getEmail());
        
        // Estatísticas de vendas
        System.out.println("\n📊 ESTATÍSTICAS DE VENDAS:");
        System.out.println("═".repeat(40));
        System.out.println("Total de filmes: " + catalogoService.getQuantidadeFilmes());
        System.out.println("Total de ingressos vendidos: " + 
                          vendaService.getTotalIngressosVendidos());
        System.out.println("Total arrecadado: R$ " + 
                          String.format("%.2f", vendaService.calcularTotalVendas()));
        
        // Calcula média por ingresso (evitando divisão por zero)
        double media = vendaService.calcularTotalVendas() / 
                      Math.max(1, vendaService.getTotalIngressosVendidos());
        System.out.println("Média por ingresso: R$ " + String.format("%.2f", media));
        
        // Espaço para futuras implementações (filmes mais populares, etc.)
        System.out.println("\n🎞️ FILMES MAIS POPULARES:");
        System.out.println("═".repeat(40));
        // Pode ser implementado posteriormente
        
        pressioneParaContinuar();
    }
    
    /**
     * Modo administrativo - adiciona novo filme ao sistema
     * Permite criar filme completo com várias sessões
     */
    private void adicionarNovoFilme() {
        ConsoleUI.limparTela();
        ConsoleUI.mostrarCabecalho("ADICIONAR NOVO FILME");
        
        System.out.println("⚠️  Modo administrativo - Adicionar novo filme\n");
        
        try {
            // Coleta informações básicas do filme
            String titulo = ConsoleUI.lerString("Título do filme: ", true);
            String genero = ConsoleUI.lerString("Gênero: ", true);
            int duracao = ConsoleUI.lerInteiro("Duração (minutos): ", 1, 300);
            String diretor = ConsoleUI.lerString("Diretor (opcional): ", false);
            String classificacao = ConsoleUI.lerString("Classificação indicativa (opcional): ", false);
            
            // Define valores padrão se opcionais estiverem vazios
            if (diretor.isEmpty()) diretor = "Desconhecido";
            if (classificacao.isEmpty()) classificacao = "Livre";
            
            // Cria o novo filme
            Filme novoFilme = new Filme(titulo, genero, duracao, diretor, classificacao);
            
            // Pergunta quantas sessões adicionar
            int numSessoes = ConsoleUI.lerInteiro(
                "\nQuantas sessões deseja adicionar? ", 1, 10
            );
            
            // Para cada sessão, coleta os dados
            for (int i = 0; i < numSessoes; i++) {
                System.out.println("\n🎭 SESSÃO " + (i + 1) + ":");
                System.out.println("─".repeat(40));
                
                // Coleta dados da sessão
                String horario = ConsoleUI.lerString("Horário (HH:MM): ", true);
                ValidadorEntrada.validarHorario(horario); // Valida formato
                
                double preco = ConsoleUI.lerDouble("Preço: R$ ", 5.0, 100.0);
                int sala = ConsoleUI.lerInteiro("Sala (número): ", 1, 20);
                int vagas = ConsoleUI.lerInteiro("Total de vagas: ", 1, 200);
                
                // Cria e adiciona a sessão ao filme
                Sessao novaSessao = new Sessao(horario, preco, sala, vagas);
                novoFilme.adicionarSessao(novaSessao);
                
                System.out.println("✅ Sessão adicionada!");
            }
            
            // Adiciona o filme completo ao sistema
            catalogoService.adicionarFilme(novoFilme);
            cinema.adicionarFilme(novoFilme);
            
            // Confirmação de sucesso
            System.out.println("\n🎉 FILME ADICIONADO COM SUCESSO!");
            System.out.println("═".repeat(50));
            System.out.println("Título: " + novoFilme.getTitulo());
            System.out.println("Sessões adicionadas: " + novoFilme.getQuantidadeSessoes());
            
            // Registra no log
            LoggerCinema.info("Novo filme adicionado: " + novoFilme.getTitulo() + 
                            " - " + novoFilme.getQuantidadeSessoes() + " sessões");
            
        } catch (CinemaException e) {
            // Erros específicos (título duplicado, dados inválidos, etc.)
            ConsoleUI.mostrarMensagem("Erro ao adicionar filme: " + e.getMessage(), "ERRO");
            LoggerCinema.erro("Erro ao adicionar filme: " + e.getMessage());
        } catch (Exception e) {
            // Erros inesperados
            ConsoleUI.mostrarMensagem("Erro inesperado: " + e.getMessage(), "ERRO");
            LoggerCinema.erro("Erro inesperado ao adicionar filme: " + e.getMessage());
        }
        
        pressioneParaContinuar();
    }
    
    /**
     * Mostra histórico de vendas (últimas 20 vendas)
     */
    private void mostrarHistoricoVendas() {
        ConsoleUI.limparTela();
        ConsoleUI.mostrarCabecalho("HISTÓRICO DE VENDAS");
        
        // Obtém todas as vendas do sistema
        List<Venda> vendas = vendaService.getVendas();
        
        if (vendas.isEmpty()) {
            ConsoleUI.mostrarMensagem("Nenhuma venda registrada ainda!", "INFO");
        } else {
            System.out.println("\n📋 ÚLTIMAS VENDAS:");
            System.out.println("═".repeat(80));
            
            // Mostra apenas as últimas 20 vendas (ou menos se não houver tantas)
            int inicio = Math.max(0, vendas.size() - 20);
            for (int i = inicio; i < vendas.size(); i++) {
                Venda venda = vendas.get(i);
                System.out.printf("%3d. %s%n", i + 1, venda.toString());
            }
            
            // Resumo no final
            System.out.println("═".repeat(80));
            System.out.printf("📊 Total de vendas: %d | 💰 Total arrecadado: R$ %.2f%n",
                vendas.size(),
                vendaService.calcularTotalVendas()
            );
        }
        
        pressioneParaContinuar();
    }
    
    /**
     * Mostra os logs do sistema (últimas entradas)
     * Útil para debug e monitoramento
     */
    private void mostrarLogs() {
        ConsoleUI.limparTela();
        ConsoleUI.mostrarCabecalho("LOGS DO SISTEMA");
        LoggerCinema.exibirLogs(); // Delega para a classe Logger
        pressioneParaContinuar();
    }
    
    // MÉTODOS SIMPLES 
    // Estes métodos são simples e delegam para outras classes
    
    private void verCatalogoCompleto() {
        ConsoleUI.limparTela();
        ConsoleUI.mostrarCabecalho("CATÁLOGO COMPLETO");
        catalogoService.exibirCatalogo(); // CatalogoService cuida dos detalhes
        pressioneParaContinuar();
    }
    
    private void verFilmesCartaz() {
        ConsoleUI.limparTela();
        ConsoleUI.mostrarCabecalho("FILMES EM CARTAZ");
        cinema.exibirFilmesEmCartaz(); // Cinema mostra seus filmes
        pressioneParaContinuar();
    }
    
    /**
     * Método utilitário para pausar a execução
     * Dá tempo do usuário ler as informações antes de continuar
     */
    private void pressioneParaContinuar() {
        ConsoleUI.pressioneParaContinuar();
    }
}
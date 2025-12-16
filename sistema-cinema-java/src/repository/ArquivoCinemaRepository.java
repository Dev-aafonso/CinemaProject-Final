// ArquivoCinemaRepository.java
package repository;

import model.Filme;
import model.Venda;
import java.util.List;
import java.util.ArrayList;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Implementação de repositório usando arquivos para persistência
 * Usa serialização Java para salvar e carregar objetos
 * É nosso "arquivista digital" que guarda tudo em arquivos .dat
 */
public class ArquivoCinemaRepository implements CinemaRepository {
    
    // Nomes dos arquivos onde guardaremos os dados
    private static final String CATALOGO_FILE = "data/catalogo.dat";
    private static final String VENDAS_FILE = "data/vendas.dat";
    
    @Override
    public void salvarCatalogo(List<Filme> filmes) throws Exception {
        criarDiretorioData(); // Garante que a pasta data existe
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(CATALOGO_FILE))) {
            oos.writeObject(filmes); // Serializa a lista inteira de uma vez!
        }
        // O try-with-resources fecha automaticamente o FileOutputStream
    }
    
    @Override
    @SuppressWarnings("unchecked") // Suprime warning de cast unchecked
    public List<Filme> carregarCatalogo() throws Exception {
        File file = new File(CATALOGO_FILE);
        if (!file.exists()) {
            return new ArrayList<>(); // Se arquivo não existe, retorna lista vazia
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(CATALOGO_FILE))) {
            return (List<Filme>) ois.readObject(); // Faz o cast para List<Filme>
        }
    }
    
    @Override
    public void registrarVenda(Venda venda) throws Exception {
        criarDiretorioData();
        // Primeiro carrega todas as vendas existentes
        List<Venda> vendas = carregarVendas();
        vendas.add(venda); // Adiciona a nova venda
        
        // Salva a lista atualizada
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(VENDAS_FILE))) {
            oos.writeObject(vendas);
        }
    }
    
    @Override
    @SuppressWarnings("unchecked")
    public List<Venda> carregarVendas() throws Exception {
        File file = new File(VENDAS_FILE);
        if (!file.exists()) {
            return new ArrayList<>(); // Arquivo não existe = lista vazia
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(VENDAS_FILE))) {
            return (List<Venda>) ois.readObject();
        }
    }
    
    // Cria o diretório "data" se ele não existir
    private void criarDiretorioData() {
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            dataDir.mkdirs(); // mkdirs cria diretórios pais também se necessário
        }
    }
}
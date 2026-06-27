package programa1;

import java.sql.Connection;         // Ponte padronizada para gerenciar a conexão com o banco
import java.sql.DriverManager;      // Classe que abre a conexão usando o driver do SQLite
import java.sql.PreparedStatement;  // Canal seguro para enviar comandos SQL com variáveis (evita ataques)
import java.sql.ResultSet;          // Tabela virtual que armazena os resultados de uma busca (SELECT)
import java.sql.Statement;          // Canal simples para enviar comandos SQL fixos (como criar tabela)

public class Main {
    public static void main(String[] args) {
        
        // "jdbc:sqlite:" avisa ao Java para usar o driver do SQLite.
        // "agenda_java.db" é o nome do arquivo que será criado na raiz do seu projeto para salvar os compromissos.
        String url = "jdbc:sqlite:agenda_java.db";

        // O bloco "try-with-resources" abre a conexão. 
        // Ele garante que a 'conexao' será FECHADA automaticamente no fim, liberando o arquivo do banco.
        try (Connection conexao = DriverManager.getConnection(url)) {
            System.out.println("Conexão com SQLite estabelecida!");

            // --- 1. CRIAR UMA TABELA DE COMPROMISSOS ---
            // Texto do comando SQL. O "IF NOT EXISTS" impede erros caso a tabela já tenha sido criada antes.
            // O SQLite não tem tipo DATE/TIME nativo, então usamos TEXT para armazenar datas e horas de forma simples.
            String sqlCriarTabela = "CREATE TABLE IF NOT EXISTS agenda ("
                                  + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                                  + "ano TEXT NOT NULL, "
                                  + "mes TEXT NOT NULL, "                                  
                                  + "dia TEXT NOT NULL, "                                  
                                  + "semana TEXT NOT NULL, "
                                  + "compromisso TEXT"
                                  + ");";
            
            // Cria um Statement (canal simples de envio) dentro de um try para fechá-lo logo após o uso
            try (Statement stmt = conexao.createStatement()) {
                stmt.execute(sqlCriarTabela); // Envia e executa o comando de criação no banco de dados
                System.out.println("Tabela 'agenda' criada ou já existente.");
            }


            // --- 2. INSERIR COMPROMISSO COM SEGURANÇA ---
            // Usamos "?" como marcadores (placeholders) para proteger o banco contra ataques de SQL Injection.
            String sqlInserir = "INSERT INTO agenda (data, compromisso, semana, hora) VALUES (?, ?, ?, ?);";
            
            // Prepara o comando SQL antes de enviar os dados reais
            try (PreparedStatement pstmt = conexao.prepareStatement(sqlInserir)) {
                
                // Substitui os "?" pelos valores correspondentes (limpando o texto automaticamente)
                pstmt.setString(1, "2026");               // 1º "?" representa a Data (Formato: ANO-MES-DIA)
                pstmt.setString(2, "06");               // 1º "?" representa a Data (Formato: ANO-MES-DIA)               
                pstmt.setString(3, "22");               // 1º "?" representa a Data (Formato: ANO-MES-DIA)
                pstmt.setString(4, "x");            // 3º "?" representa a Semana                
                pstmt.setString(5, "Reunião de Alinhamento");   // 2º "?" representa o Compromisso

//                pstmt.setString(4, "14:30");                    // 4º "?" representa a Hora
                
                // O executeUpdate() roda o comando e altera o banco (usado para INSERT, UPDATE e DELETE)
                pstmt.executeUpdate();
                System.out.println("Compromisso inserido com sucesso!");
                
            } catch (Exception e) {
                // Captura erros específicos dessa inserção se algo falhar
                System.out.println("Erro ao inserir compromisso: " + e.getMessage());
            }


            // --- 3. LER / CONSULTAR OS COMPROMISSOS ---
            // Comando SQL para buscar todos os registros da tabela agenda
            String sqlConsultar = "SELECT id, data, compromisso, semana, hora FROM agenda;";
            
            // Criamos o Statement para a busca e guardamos o resultado dentro do ResultSet (rs)
            try (Statement stmt = conexao.createStatement();
                 ResultSet rs = stmt.executeQuery(sqlConsultar)) { // executeQuery() é exclusivo para buscas (SELECT)
                
                System.out.println("\n--- Seus Compromissos Agendados ---");
                
                // O método rs.next() move para a próxima linha do resultado.
                // Enquanto houver uma linha de dados cadastrada, o loop continua rodando.
                while (rs.next()) {
                    
                    // rs.getInt("coluna") e rs.getString("coluna") pegam o valor da linha atual
                    // e convertem o dado do banco de dados diretamente para variáveis do Java.
                    int id = rs.getInt("id");
                    String data = rs.getString("data");
                    String compromisso = rs.getString("compromisso");
                    String semana = rs.getString("semana");
                    String hora = rs.getString("hora");
                    
                    // Exibe os dados capturados da linha atual no terminal
                    System.out.println("ID: " + id 
                                     + " | Data: " + data 
                                     + " (" + semana + ")"
                                     + " | Hora: " + hora 
                                     + " | Evento: " + compromisso);
                }
            } // Ao chegar aqui, o ResultSet (rs) e o Statement (stmt) são fechados automaticamente

        } catch (Exception e) {
            // Se qualquer linha do bloco principal falhar (falta de driver, erro de escrita, etc),
            // o Java entra aqui e mostra o erro exato, sem fechar o programa bruscamente.
            System.err.println("Erro ao conectar ou operar o banco: " + e.getMessage());
        }
    } // Ao sair deste método, a 'conexao' com o banco de dados é finalizada com segurança
}

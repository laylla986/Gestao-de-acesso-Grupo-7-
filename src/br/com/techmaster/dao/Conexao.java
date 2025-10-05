package br.com.techmaster.dao; 

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    private static final String JDBC_URL = "jdbc:h2:file:C:/Users/Windows/gestao_acesso";
    private static final String USUARIO = "sa"; 
    private static final String SENHA = "";   

    /**
     * 
     * @return
     */
    public static Connection conectar() {
        try {
           
            Class.forName("org.h2.Driver");
            
          
            Connection conn = DriverManager.getConnection(JDBC_URL, USUARIO, SENHA);
            return conn;
            
        } catch (ClassNotFoundException e) {
           
            System.err.println("ERRO: Driver JDBC H2 não encontrado. Verifique se o JAR foi adicionado corretamente ao Build Path.");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
       
            System.err.println("ERRO: Falha ao conectar ao banco de dados. Verifique a URL ou se o arquivo .mv.db está na pasta de usuário.");
            e.printStackTrace();
            return null;
        }
    }
    
    /**
    
     */
    public static void fecharConexao(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar a conexão.");
                e.printStackTrace();
            }
        }
    }
}

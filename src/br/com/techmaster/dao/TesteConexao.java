package br.com.techmaster.dao;

import java.sql.Connection;

public class TesteConexao {
    
    public static void main(String[] args) {
        System.out.println("Tentando conectar ao banco de dados...");
        
        Connection conn = Conexao.conectar();
        
        if (conn != null) {
            System.out.println("SUCESSO: Conexão com o H2 estabelecida com êxito!");
            Conexao.fecharConexao(conn);
        } else {
            System.out.println("FALHA: Não foi possível conectar ao H2.");
        }
    }
}
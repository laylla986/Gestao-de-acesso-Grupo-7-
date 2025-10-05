package br.com.techmaster.dao;

import br.com.techmaster.modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class UsuarioDAO {
	 private void registrarLog(int idUsuario, String tipoAcao, String detalhes) {
	        String sql = "INSERT INTO LOG_ACESSO (ID_USUARIO, DATA_HORA, TIPO_ACAO, DETALHES_ACAO) VALUES (?, ?, ?, ?)";
	        
	      
	        Integer idUserLog = idUsuario > 0 ? idUsuario : null; 
	        
	        try (Connection conn = Conexao.conectar();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setObject(1, idUserLog);
	            ps.setTimestamp(2, new Timestamp(System.currentTimeMillis()));
	            ps.setString(3, tipoAcao);
	            ps.setString(4, detalhes);
	            ps.executeUpdate();
	            
	        } catch (SQLException e) {
	            System.err.println("Erro ao registrar log de acesso: " + e.getMessage());
	            e.printStackTrace();
	        }
	    }

	    /**
	     * 
	     * @param 
	     * @param 
	     * @return
	     */
	    public Usuario autenticar(String login, String senha) {
	       
	        String sql = "SELECT * FROM USUARIO WHERE LOGIN = ? AND ATIVO = TRUE";
	        
	        Usuario usuario = null;
	        int idUsuarioTentativa = -1; 
	        
	        try (Connection conn = Conexao.conectar();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setString(1, login);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	          
	                usuario = new Usuario();
	                usuario.setIdUsuario(rs.getInt("ID_USUARIO"));
	                usuario.setLogin(rs.getString("LOGIN"));
	                usuario.setNomeCompleto(rs.getString("NOME_COMPLETO"));
	                usuario.setIdPerfil(rs.getInt("ID_PERFIL"));
	                usuario.setAtivo(rs.getBoolean("ATIVO"));
	                
	                String senhaBanco = rs.getString("SENHA");
	                idUsuarioTentativa = usuario.getIdUsuario(); 

	              
	            
	                if (senha.equals(senhaBanco)) {
	               
	                    registrarLog(idUsuarioTentativa, "LOGIN_SUCESSO", "Usuário autenticado.");
	                    return usuario; 
	                }
	            }

	           
	            if (idUsuarioTentativa == -1) {
	         
	                registrarLog(0, "LOGIN_FALHA", "Tentativa de login com usuário inexistente: " + login);
	            } else {
	               
	                registrarLog(idUsuarioTentativa, "LOGIN_FALHA", "Senha incorreta para o login: " + login);
	            }
	            return null; 
	            
	        } catch (SQLException e) {
	            System.err.println("Erro durante a autenticação: " + e.getMessage());
	            e.printStackTrace();
	            registrarLog(0, "ERRO_LOGIN", "Erro de sistema ao tentar autenticar login: " + login);
	            return null;
	        }
	    }
	}



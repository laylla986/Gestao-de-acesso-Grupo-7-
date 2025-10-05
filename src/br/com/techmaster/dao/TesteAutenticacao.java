package br.com.techmaster.dao; 

import br.com.techmaster.modelo.Usuario;

public class TesteAutenticacao {

    public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();
        
        System.out.println("--- Teste 1: Login de Administrador (admin/admin123) ---");
        Usuario admin = dao.autenticar("admin", "admin123");
        
        if (admin != null) {
            System.out.println("Login SUCESSO! Bem-vindo: " + admin.getNomeCompleto());
            System.out.println("Seu Perfil ID é: " + admin.getIdPerfil());
        } else {
            System.out.println("Login FALHOU. Verifique as credenciais.");
        }
        
        System.out.println("\n");
        
        System.out.println("--- Teste 2: Login com Falha (Senha Incorreta) ---");
        Usuario falhaSenha = dao.autenticar("admin", "senhaerrada");
        
        if (falhaSenha != null) {
             System.out.println("Login SUCESSO (inesperado).");
        } else {
             System.out.println("Login FALHOU (Esperado). Log de falha registrado.");
        }
        
        System.out.println("\n");
        
        System.out.println("--- Teste 3: Login com Falha (Usuário Inexistente) ---");
        Usuario falhaUser = dao.autenticar("usuario_x", "qualquercoisa");
        
        if (falhaUser != null) {
             System.out.println("Login SUCESSO (inesperado).");
        } else {
             System.out.println("Login FALHOU (Esperado). Log de falha registrado.");
        }
    }
}
package br.com.techmaster.apresentacao;


import br.com.techmaster.dao.UsuarioDAO;
import br.com.techmaster.modelo.Usuario;
import javax.swing.*; 
import java.awt.*;   
import java.awt.event.ActionListener; 
import java.awt.event.ActionEvent;  


public class TelaLogin extends JFrame implements ActionListener {


    private JLabel labelLogin;
    private JLabel labelSenha;
    private JTextField campoLogin;
    private JPasswordField campoSenha; 
    private JLabel labelStatus; 
    private JButton botaoLogin; 
    private JLabel labelEsqueceuSenha; 
    
    public TelaLogin() {
        super("Sistema de Gestão de Acesso - Login");
        
       
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
       
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); 

   
        labelLogin = new JLabel("Login:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        add(labelLogin, gbc);

        campoLogin = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(campoLogin, gbc);

        labelSenha = new JLabel("Senha:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        add(labelSenha, gbc);

        campoSenha = new JPasswordField(15);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(campoSenha, gbc);

     
        botaoLogin = new JButton("Entrar");
        botaoLogin.addActionListener(this);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        add(botaoLogin, gbc);

    
        labelStatus = new JLabel("");
        labelStatus.setForeground(Color.RED);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2; 
        gbc.anchor = GridBagConstraints.CENTER;
        add(labelStatus, gbc);
        
      
        setLocationRelativeTo(null);
    }

   
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == botaoLogin) {
            realizarLogin();
        }
    }


    private void realizarLogin() {
        String login = campoLogin.getText();
        String senha = new String(campoSenha.getPassword());

        if (login.isEmpty() || senha.isEmpty()) {
            labelStatus.setText("Preencha todos os campos.");
            return;
        }

        UsuarioDAO dao = new UsuarioDAO();
        Usuario usuarioLogado = dao.autenticar(login, senha);

        if (usuarioLogado != null) {
            labelStatus.setForeground(Color.BLUE);
            labelStatus.setText("Bem-vindo(a), " + usuarioLogado.getNomeCompleto() + "!");
            
            JOptionPane.showMessageDialog(this, "Sucesso no login! Abrindo...");
            
        } else {
            labelStatus.setForeground(Color.RED);
            labelStatus.setText("Login ou senha inválidos.");
            campoSenha.setText("");
        }
    }

   
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });
    }
}
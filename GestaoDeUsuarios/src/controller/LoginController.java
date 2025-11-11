/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import DAO.UsuarioDao;
import javax.swing.JOptionPane;
import model.Usuario;
import view.LoginView;
import view.PrincipalView;
import controller.UsuarioController;
/**
 *
 * @author PCFernando
 */
public class LoginController {
    private final LoginView view;
    
    public LoginController(LoginView view) {
        this.view = view;
        
        initController();
    }
    
    private void initController() {
        this.view.getBtnEntrar().addActionListener(e -> autenticar());
    }
    
    private void autenticar() {
        String login = view.getTxtLogin().getText();
        String senha = new String(view.getTxtSenha().getPassword());
        if (login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Login e Senha devem ser preenchidos", "Erro", JOptionPane.ERROR_MESSAGE);
            return; 
        }
        UsuarioDao dao = new UsuarioDao();
        Usuario usuarioAutenticado = dao.verificarLogin(login, senha);
        if (usuarioAutenticado != null) { //Verificação de login válido
            PrincipalView principalView = new PrincipalView();
            UsuarioController usuarioController = new UsuarioController(principalView);
            principalView.setVisible(true); //Torna a próxima tela visivel
            this.view.dispose(); //Fecha a tela de login
            
        } else {
            JOptionPane.showMessageDialog(view, "Login ou Senha inválidos", "Erro ao fazer Login", JOptionPane.ERROR_MESSAGE);
        }
    }
}

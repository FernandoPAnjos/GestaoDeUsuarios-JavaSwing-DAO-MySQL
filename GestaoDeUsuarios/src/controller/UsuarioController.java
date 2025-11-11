/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import DAO.UsuarioDao;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.Usuario;
import view.PrincipalView;
/**
 *
 * @author PCFernando
 */
public class UsuarioController {
    private final PrincipalView view;
    private final UsuarioDao dao;

    public UsuarioController(PrincipalView view) {
        this.view = view;
        this.dao = new UsuarioDao(); 
        
        initController();
        
        carregarTabela();
    }

    private void initController() {
        this.view.getBtnCadastrar().addActionListener(e -> cadastrar());

        this.view.getBtnEditar().addActionListener(e -> editar());

        this.view.getBtnExcluir().addActionListener(e -> excluir());

        this.view.getTblUsuarios().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int linhaSelecionada = view.getTblUsuarios().getSelectedRow();
                
                if (linhaSelecionada != -1) {
                    preencherCampos(linhaSelecionada);
                }
            }
        });
    }

    private void carregarTabela() {
        List<Usuario> usuarios = dao.listar(); //Chama a função listar do package DAO

        DefaultTableModel model = (DefaultTableModel) view.getTblUsuarios().getModel();

        model.setRowCount(0);

        for (Usuario u : usuarios) {
            model.addRow(new Object[]{
                u.getId(),
                u.getNome(),
                u.getLogin()
            });
        }
    }

    private void cadastrar() {
        String nome = view.getTxtNome().getText();
        String login = view.getTxtLogin().getText();
        String senha = view.getTxtSenha().getText();

        if (nome.isEmpty() || login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Todos os campos devem ser preenchidos.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Usuario novoUsuario = new Usuario(nome, login, senha); // Usa o construtor sem o ID para o cadastro

        dao.cadastrar(novoUsuario); //Chama a função cadastrar do package DAO

        carregarTabela();
        limparCampos();
    }

    private void editar() {
        String idStr = view.getTxtId().getText();
        String nome = view.getTxtNome().getText();
        String login = view.getTxtLogin().getText();
        String senha = view.getTxtSenha().getText();

        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Selecione um usuário na tabela para editar", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
         if (nome.isEmpty() || login.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Nome e Login são obrigatórios", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int id = Integer.parseInt(idStr);
        Usuario usuarioEditado = new Usuario(id, nome, login, senha); //Nesse caso utiliza o construtor com o ID

        dao.editar(usuarioEditado); //Chama a função de edição do package DAO

        carregarTabela();
        limparCampos();
    }

    private void excluir() {
        String idStr = view.getTxtId().getText();

        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Selecione um usuário na tabela para excluir", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(view, "Deseja realmente excluir este usuário?", "Confirmação de Exclusão",JOptionPane.YES_NO_OPTION);

        if (resposta == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(idStr);
            dao.excluir(id); // Chama a função de exclusão do package DAO

            carregarTabela();
            limparCampos();
        }
    }

    private void preencherCampos(int linha) {
        JTable tabela = view.getTblUsuarios(); //Recupera a configuração da tabela

        String id = tabela.getValueAt(linha, 0).toString(); //Preenche os TextFields com as informações da tabela
        String nome = tabela.getValueAt(linha, 1).toString();
        String login = tabela.getValueAt(linha, 2).toString();
        
        view.getTxtId().setText(id);
        view.getTxtNome().setText(nome);
        view.getTxtLogin().setText(login);
        view.getTxtSenha().setText(""); //Não mostra a senha, apenas permite alterar para uma nova
    }
    private void limparCampos() { //Limpa todos os campos em seguida
        view.getTxtId().setText("");
        view.getTxtNome().setText("");
        view.getTxtLogin().setText("");
        view.getTxtSenha().setText("");
        view.getTxtNome().requestFocus();
    }
}

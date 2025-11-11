/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.ConnectionFactory;
import model.Usuario;
/**
 *
 * @author PCFernando
 */
public class UsuarioDao {
    
    public Usuario verificarLogin(String login, String senha) {
        String sql = "SELECT * FROM t_usuarios WHERE login = ? AND senha = ?";
        
        Usuario usuario = null;

        try (Connection conn = (Connection) ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, login);
            stmt.setString(2, senha);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setId(rs.getInt("id"));
                    usuario.setNome(rs.getString("nome"));
                    usuario.setLogin(rs.getString("login"));
                    usuario.setSenha(rs.getString("senha"));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao verificar o login: " + e.getMessage());
            e.printStackTrace();
        }
        
        return usuario;
    }
    
    public void cadastrar(Usuario usuario) {
        String sql = "INSERT INTO t_usuarios (nome, login, senha) VALUES (?, ?, ?)";

        try (Connection conn = (Connection) ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getLogin());
            stmt.setString(3, usuario.getSenha());

            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "O usuário foi cadastrado com sucesso");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar o usuário: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<Usuario> listar() {
        String sql = "SELECT * FROM t_usuarios";
        
        List<Usuario> usuarios = new ArrayList<>();

        try (Connection conn = (Connection) ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setLogin(rs.getString("login"));
                usuario.setSenha(rs.getString("senha")); 
                usuarios.add(usuario);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar os usuários: " + e.getMessage());
            e.printStackTrace();
        }
        
        return usuarios;
    }

    public void editar(Usuario usuario) {
        String sql = "UPDATE t_usuarios SET nome = ?, login = ?, senha = ? WHERE id = ?";

        try (Connection conn = (Connection) ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getLogin());
            stmt.setString(3, usuario.getSenha());
            stmt.setInt(4, usuario.getId());
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "O usuário foi atualizado com sucesso");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar o usuário: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM t_usuarios WHERE id = ?";

        try (Connection conn = (Connection) ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "O usuário foi excluido com sucesso");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir o usuário: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

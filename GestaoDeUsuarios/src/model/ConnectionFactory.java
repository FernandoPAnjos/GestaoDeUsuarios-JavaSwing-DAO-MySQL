/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author PCFernando
 */
public class ConnectionFactory { //Classe de conexão com o banco
    
    private static final String URL = "jdbc:mysql://localhost:3306/usuarios"; //DATABASE usuarios
    private static final String USER = "SEU_USUARIO";
    private static final String PASSWORD = "SUA_SENHA";
    
    public static Connection getConnection() {
        try {
            return (Connection) DriverManager.getConnection(URL, USER, PASSWORD);
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro na conexão com o banco de dados: ", e);
        }
    }
}

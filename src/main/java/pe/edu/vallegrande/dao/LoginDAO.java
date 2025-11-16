package pe.edu.vallegrande.dao;

import pe.edu.vallegrande.database.ConnectionFactory;
import pe.edu.vallegrande.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDAO {

    public Usuario login(String email, String password) {
        Usuario usuario = null;

        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);       // aquí usamos email
            stmt.setString(2, password);    // contraseña en texto plano

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("name"));
                usuario.setCorreo(rs.getString("email"));
                usuario.setPassword(rs.getString("password"));
                usuario.setRol(rs.getString("role"));
            }

        } catch (SQLException e) {
            System.err.println("❌ Error al verificar usuario: " + e.getMessage());
        }

        return usuario;
    }
}

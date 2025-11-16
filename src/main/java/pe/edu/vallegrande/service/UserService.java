package pe.edu.vallegrande.service;

import pe.edu.vallegrande.database.ConnectionFactory;
import pe.edu.vallegrande.model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserService {

    // --- LOGIN: cualquier contraseña pasa ---
    public User login(String correo, String password) {
        User user = null;
        String sql = "SELECT id, CONCAT(nombre, ' ', apellido) AS nombre_completo, dni, correo, telefono, rol, fecha_creacion " +
                "FROM usuario WHERE correo = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, correo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setId(rs.getLong("id"));
                user.setNombreCompleto(rs.getString("nombre_completo"));
                user.setDni(rs.getString("dni"));
                user.setCorreoElectronico(rs.getString("correo"));
                user.setTelefono(rs.getString("telefono"));
                user.setRol(rs.getString("rol"));
                user.setFechaCreacion(rs.getString("fecha_creacion"));
                System.out.println("✅ Usuario autenticado: " + user.getNombreCompleto());
            } else {
                System.out.println("⚠️ Usuario no encontrado: " + correo);
            }

        } catch (SQLException e) {
            System.err.println("❌ Error al iniciar sesión: " + e.getMessage());
        }

        return user;
    }

    // --- LISTAR USUARIOS ---
    public List<User> listarUsuarios() {
        List<User> usuarios = new ArrayList<>();
        String sql = "SELECT id, CONCAT(nombre, ' ', apellido) AS nombre_completo, dni, correo AS correoElectronico, telefono, rol, fecha_creacion FROM usuario";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setNombreCompleto(rs.getString("nombre_completo"));
                user.setDni(rs.getString("dni"));
                user.setCorreoElectronico(rs.getString("correoElectronico"));
                user.setTelefono(rs.getString("telefono"));
                user.setRol(rs.getString("rol"));
                user.setFechaCreacion(rs.getString("fecha_creacion"));
                usuarios.add(user);
            }

        } catch (SQLException e) {
            System.err.println("❌ Error al listar usuarios: " + e.getMessage());
        }
        return usuarios;
    }

    // --- REGISTRAR USUARIO ---
    public void registrarUsuario(User user) {
        String sql = "INSERT INTO usuario (nombre, apellido, dni, correo, telefono, rol, fecha_creacion) VALUES (?, ?, ?, ?, ?, ?, NOW())";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String[] nombres = user.getNombreCompleto().trim().split(" ", 2);
            String nombre = nombres.length > 0 ? nombres[0] : "";
            String apellido = nombres.length > 1 ? nombres[1] : "";

            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, user.getDni());
            ps.setString(4, user.getCorreoElectronico());
            ps.setString(5, user.getTelefono());
            ps.setString(6, user.getRol());

            ps.executeUpdate();
            System.out.println("✅ Usuario registrado correctamente: " + user.getNombreCompleto());

        } catch (SQLException e) {
            System.err.println("❌ Error al registrar usuario: " + e.getMessage());
        }
    }

    // --- ACTUALIZAR USUARIO ---
    public void actualizarUsuario(User user) {
        String sql = "UPDATE usuario SET nombre=?, apellido=?, dni=?, correo=?, telefono=?, rol=? WHERE id=?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String[] nombres = user.getNombreCompleto().trim().split(" ", 2);
            String nombre = nombres.length > 0 ? nombres[0] : "";
            String apellido = nombres.length > 1 ? nombres[1] : "";

            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, user.getDni());
            ps.setString(4, user.getCorreoElectronico());
            ps.setString(5, user.getTelefono());
            ps.setString(6, user.getRol());
            ps.setLong(7, user.getId());

            ps.executeUpdate();
            System.out.println("✅ Usuario actualizado correctamente: " + user.getNombreCompleto());

        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar usuario: " + e.getMessage());
        }
    }

    // --- ELIMINAR USUARIO ---
    public void eliminarUsuario(Long id) {
        String sql = "DELETE FROM usuario WHERE id=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();
            System.out.println("✅ Usuario eliminado correctamente. ID: " + id);

        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar usuario: " + e.getMessage());
        }
    }
}

package pe.edu.vallegrande.dao;

import pe.edu.vallegrande.database.ConnectionFactory;
import pe.edu.vallegrande.model.Usuario;

import javax.swing.*;
import java.sql.*;
import java.sql.Date;     // ✅ Asegura el uso del tipo SQL correcto
import java.sql.Types;    // ✅ Necesario para ps.setNull(10, Types.DATE)
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // ===============================
    // MÉTODO LISTAR
    // ===============================
    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario";

        try (Connection cn = ConnectionFactory.getConnection();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("dni"),
                        rs.getDate("fecha_nacimiento").toLocalDate(),
                        rs.getString("sexo"),
                        rs.getString("direccion"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getString("rol"),
                        rs.getDate("fecha_ingreso").toLocalDate(),
                        rs.getBoolean("activo")
                ));
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "❌ Error al listar usuarios:\n" + e.getMessage(),
                    "Error SQL", JOptionPane.ERROR_MESSAGE);
        }
        return lista;
    }

    // ===============================
    // MÉTODO INSERTAR
    // ===============================
    public void insertar(Usuario u) {
        String sql = """
            INSERT INTO usuario(nombre, apellido, dni, fecha_nacimiento, sexo,
            direccion, telefono, correo, rol, fecha_ingreso, activo)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection cn = ConnectionFactory.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, u.getNombre().trim());
            ps.setString(2, u.getApellido().trim());
            ps.setString(3, u.getDni().trim());
            ps.setDate(4, Date.valueOf(u.getFechaNacimiento()));
            ps.setString(5, u.getSexo().trim());
            ps.setString(6, u.getDireccion() != null ? u.getDireccion().trim() : null);
            ps.setString(7, u.getTelefono() != null ? u.getTelefono().trim() : null);
            ps.setString(8, u.getCorreo() != null ? u.getCorreo().trim() : null);
            ps.setString(9, u.getRol().trim());

            if (u.getFechaIngreso() != null)
                ps.setDate(10, Date.valueOf(u.getFechaIngreso()));
            else
                ps.setNull(10, Types.DATE);

            ps.setBoolean(11, u.isActivo());

            int filas = ps.executeUpdate();
            if (filas > 0)
                JOptionPane.showMessageDialog(null, "✅ Usuario registrado correctamente.");
            else
                JOptionPane.showMessageDialog(null, "⚠️ No se insertó ningún registro.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "❌ Error al insertar usuario:\n" + e.getMessage(),
                    "Error SQL", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===============================
    // MÉTODO ACTUALIZAR
    // ===============================
    public void actualizar(Usuario u) {
        String sql = """
            UPDATE usuario SET nombre=?, apellido=?, dni=?, fecha_nacimiento=?, sexo=?,
            direccion=?, telefono=?, correo=?, rol=?, fecha_ingreso=?, activo=? WHERE id=?
        """;

        try (Connection cn = ConnectionFactory.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, u.getNombre().trim());
            ps.setString(2, u.getApellido().trim());
            ps.setString(3, u.getDni().trim());
            ps.setDate(4, Date.valueOf(u.getFechaNacimiento()));
            ps.setString(5, u.getSexo().trim());
            ps.setString(6, u.getDireccion() != null ? u.getDireccion().trim() : null);
            ps.setString(7, u.getTelefono() != null ? u.getTelefono().trim() : null);
            ps.setString(8, u.getCorreo() != null ? u.getCorreo().trim() : null);
            ps.setString(9, u.getRol().trim());

            if (u.getFechaIngreso() != null)
                ps.setDate(10, Date.valueOf(u.getFechaIngreso()));
            else
                ps.setNull(10, Types.DATE);

            ps.setBoolean(11, u.isActivo());
            ps.setInt(12, u.getId());

            int filas = ps.executeUpdate();
            if (filas > 0)
                JOptionPane.showMessageDialog(null, "✅ Usuario actualizado correctamente.");
            else
                JOptionPane.showMessageDialog(null, "⚠️ No se encontró el usuario para actualizar.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "❌ Error al actualizar usuario:\n" + e.getMessage(),
                    "Error SQL", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===============================
    // MÉTODO ELIMINAR
    // ===============================
    public void eliminar(int id) {
        String sql = "DELETE FROM usuario WHERE id=?";

        try (Connection cn = ConnectionFactory.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filas = ps.executeUpdate();

            if (filas > 0)
                JOptionPane.showMessageDialog(null, "🗑️ Usuario eliminado correctamente.");
            else
                JOptionPane.showMessageDialog(null, "⚠️ No se encontró el usuario a eliminar.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "❌ Error al eliminar usuario:\n" + e.getMessage(),
                    "Error SQL", JOptionPane.ERROR_MESSAGE);
        }
    }
}

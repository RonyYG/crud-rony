package pe.edu.vallegrande.dao;

import pe.edu.vallegrande.model.Usuario;
import pe.edu.vallegrande.database.ConnectionFactory;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    private Connection connection;

    public UsuarioDAO() {
        connection = ConnectionFactory.getConnection();
    }

    // Registrar usuario
    public boolean registrarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuario (nombre, apellido, fechaNacimiento, direccion, telefono, correo, password, rol, fechaIngreso, activo) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setDate(3, Date.valueOf(usuario.getFechaNacimiento()));
            ps.setString(4, usuario.getDireccion());
            ps.setString(5, usuario.getTelefono());
            ps.setString(6, usuario.getCorreo());
            ps.setString(7, BCrypt.hashpw(usuario.getPassword(), BCrypt.gensalt()));
            ps.setString(8, usuario.getRol());
            ps.setDate(9, Date.valueOf(usuario.getFechaIngreso()));
            ps.setBoolean(10, usuario.isActivo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Login
    public Usuario login(String correo, String password) {
        String sql = "SELECT * FROM usuario WHERE correo = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, correo.trim());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String hashed = rs.getString("password").trim();
                if (BCrypt.checkpw(password.trim(), hashed)) {
                    return mapUsuario(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Listar todos los usuarios
    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapUsuario(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Buscar usuario por ID
    public Usuario buscarUsuarioPorId(int id) {
        String sql = "SELECT * FROM usuario WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapUsuario(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Actualizar usuario
    public boolean actualizarUsuario(Usuario u) {
        String sql = "UPDATE usuario SET nombre=?, apellido=?, fechaNacimiento=?, direccion=?, telefono=?, correo=?, password=?, rol=?, fechaIngreso=?, activo=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellido());
            ps.setDate(3, Date.valueOf(u.getFechaNacimiento()));
            ps.setString(4, u.getDireccion());
            ps.setString(5, u.getTelefono());
            ps.setString(6, u.getCorreo());
            ps.setString(7, BCrypt.hashpw(u.getPassword(), BCrypt.gensalt()));
            ps.setString(8, u.getRol());
            ps.setDate(9, Date.valueOf(u.getFechaIngreso()));
            ps.setBoolean(10, u.isActivo());
            ps.setInt(11, u.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar usuario
    public boolean eliminarUsuario(int id) {
        String sql = "DELETE FROM usuario WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Mapear ResultSet a Usuario
    private Usuario mapUsuario(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setId(rs.getInt("id"));
        u.setNombre(rs.getString("nombre"));
        u.setApellido(rs.getString("apellido"));
        u.setFechaNacimiento(rs.getDate("fechaNacimiento").toLocalDate());
        u.setDireccion(rs.getString("direccion"));
        u.setTelefono(rs.getString("telefono"));
        u.setCorreo(rs.getString("correo"));
        u.setPassword(rs.getString("password"));
        u.setRol(rs.getString("rol"));
        u.setFechaIngreso(rs.getDate("fechaIngreso").toLocalDate());
        u.setActivo(rs.getBoolean("activo"));
        return u;
    }
}
